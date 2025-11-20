package com.Geetha.digitalLibrary.mapper;

import com.Geetha.digitalLibrary.dto.BookDTO;
import com.Geetha.digitalLibrary.entity.Book;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Builder
@Component
public class BookMapper {

    public BookDTO toDto(Book book){
        if(book == null) return null;
        return BookDTO.builder()
                .id(book.getId())
                .name(book.getName())
                .author(book.getAuthor())
                .price(book.getPrice())
                .isbn(book.getIsbn())
                .build();
    }

    public Book toEntity(BookDTO dto){
        if(dto == null) return null;
        return Book.builder()
                .id(dto.getId())
                .name(dto.getName())
                .author(dto.getAuthor())
                .price(dto.getPrice())
                .isbn(dto.getIsbn())
                .build();
    }

    public List<BookDTO> toDtoList(List<Book> books){
        return books.stream().map(this::toDto).collect(Collectors.toList());
    }
}

