package com.Geetha.digitalLibrary.mapper;

import com.Geetha.digitalLibrary.dto.BookStatsDTO;
import com.Geetha.digitalLibrary.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookStatsMapper {

    /**
     * Converts a Book entity and its issue count into BookStatsDTO
     *
     * @param book the Book entity
     * @param issueCount how many times the book has been issued
     * @return BookStatsDTO ready for API
     */
    public BookStatsDTO toDto(Book book, Long issueCount) {
        if (book == null) return null;

        return BookStatsDTO.builder()
                .bookName(book.getName())
                .author(book.getAuthor())
                .issueCount(issueCount)
                .build();
    }
}
