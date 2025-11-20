package com.Geetha.digitalLibrary.service;

import com.Geetha.digitalLibrary.dto.BookIssueDTO;
import com.Geetha.digitalLibrary.dto.BookStatsDTO;
import com.Geetha.digitalLibrary.entity.Book;
import com.Geetha.digitalLibrary.entity.BookIssue;
import com.Geetha.digitalLibrary.entity.User;
import com.Geetha.digitalLibrary.enums.IssueStatus;
import com.Geetha.digitalLibrary.mapper.BookIssueMapper;
import com.Geetha.digitalLibrary.repository.jpa.BookIssueRepository;
import com.Geetha.digitalLibrary.repository.jpa.BookRepository;
import com.Geetha.digitalLibrary.repository.jpa.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookIssueService {
    private final BookIssueRepository bookIssueRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final BookIssueMapper bookIssueMapper;

    public List<BookIssueDTO> getActiveIssueByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        List<BookIssue> activeIssues = bookIssueRepository.findByUserAndStatus(user, IssueStatus.ACTIVE);
        LocalDate today = LocalDate.now();

        for (BookIssue issue : activeIssues) {
            if (issue.getExpiryDate().isBefore(today)) {
                issue.setStatus(IssueStatus.OVERDUE);
                bookIssueRepository.save(issue);
            }
        }

        return bookIssueMapper.toDtoList(bookIssueRepository.findByUserAndStatus(user, IssueStatus.ACTIVE));
    }

    public BookIssueDTO issueBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));

        List<BookIssue> activeIssues = bookIssueRepository.findByUserAndStatus(user, IssueStatus.ACTIVE);
        if (activeIssues.size() >= user.getSubscriptionType().getBookLimit()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Subscription limit exceeded");
        }

        LocalDate expiryDate = LocalDate.now().plusDays(user.getSubscriptionType().getExpiryDays());
        BookIssue issue = BookIssue.builder()
                .book(book)
                .user(user)
                .issueDate(LocalDate.now())
                .expiryDate(expiryDate)
                .status(IssueStatus.ACTIVE)
                .build();

        return bookIssueMapper.toDto(bookIssueRepository.save(issue));
    }

    public BookIssueDTO returnBook(Long issueId) {
        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Issue not found"));

        if (issue.getStatus() == IssueStatus.RETURNED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book is already returned");
        }

        issue.setStatus(IssueStatus.RETURNED);
        return bookIssueMapper.toDto(bookIssueRepository.save(issue));
    }

    public BookIssueDTO markBookAsLost(Long issueId) {
        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Issue not found"));

        if (issue.getStatus() == IssueStatus.RETURNED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book is already returned");
        }

        issue.setStatus(IssueStatus.LOST);
        return bookIssueMapper.toDto(bookIssueRepository.save(issue));
    }

    public List<BookStatsDTO> getTopIssuedBooks(int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return bookIssueRepository.findTopIssuedBooks(pageable);
    }
}

