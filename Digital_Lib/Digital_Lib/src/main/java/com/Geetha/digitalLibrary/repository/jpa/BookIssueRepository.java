package com.Geetha.digitalLibrary.repository.jpa;

import com.Geetha.digitalLibrary.dto.BookStatsDTO;
import com.Geetha.digitalLibrary.entity.BookIssue;
import com.Geetha.digitalLibrary.entity.User;
import com.Geetha.digitalLibrary.enums.IssueStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookIssueRepository extends JpaRepository<BookIssue,Long> {
    List<BookIssue> findByUserAndStatus(User user, IssueStatus status);

    @Query("SELECT new com.jasveer.digitalLibrary.dto.BookStatsDTO(b.book.name, b.book.author, COUNT(b)) " +
            "FROM BookIssue b " +
            "GROUP BY b.book.id, b.book.name, b.book.author " +
            "ORDER BY COUNT(b) DESC")
    List<BookStatsDTO> findTopIssuedBooks(Pageable pageable);



}
