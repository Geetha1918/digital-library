package com.Geetha.digitalLibrary.mapper;

import com.Geetha.digitalLibrary.dto.BookIssueDTO;
import com.Geetha.digitalLibrary.entity.Book;
import com.Geetha.digitalLibrary.entity.BookIssue;
import com.Geetha.digitalLibrary.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookIssueMapper {

    private final BookMapper bookMapper;
    private final UserMapper userMapper;

    // Inject BookMapper and UserMapper for nested mapping if needed
    public BookIssueMapper(BookMapper bookMapper, UserMapper userMapper) {
        this.bookMapper = bookMapper;
        this.userMapper = userMapper;
    }

    public BookIssueDTO toDto(BookIssue entity) {
        if (entity == null) return null;

        return BookIssueDTO.builder()
                .id(entity.getId())
                .bookId(entity.getBook() != null ? entity.getBook().getId() : null)
                .userId(entity.getUser() != null ? entity.getUser().getId() : null)
                .issueDate(entity.getIssueDate())
                .expiryDate(entity.getExpiryDate())
                .status(entity.getStatus())
                .build();
    }

    public BookIssue toEntity(BookIssueDTO dto) {
        if (dto == null) return null;

        BookIssue issue = new BookIssue();
        issue.setId(dto.getId());
        issue.setIssueDate(dto.getIssueDate());
        issue.setExpiryDate(dto.getExpiryDate());
        issue.setStatus(dto.getStatus());

        if (dto.getBookId() != null) {
            Book book = new Book();
            book.setId(dto.getBookId());
            issue.setBook(book);
        }

        if (dto.getUserId() != null) {
            User user = new User();
            user.setId(dto.getUserId());
            issue.setUser(user);
        }

        return issue;
    }

    public List<BookIssueDTO> toDtoList(List<BookIssue> issues) {
        return issues.stream().map(this::toDto).collect(Collectors.toList());
    }
}
