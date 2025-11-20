package com.Geetha.digitalLibrary.entity;


import com.Geetha.digitalLibrary.enums.IssueStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "book_issue")
public class BookIssue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "bookId")
    private Book book;

    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;

    @Column(name = "issueDate",nullable = false)
    private LocalDate issueDate ;

    @Column(name = "expiryDate",nullable = false)
    private LocalDate expiryDate;

    @Column(name = "status",nullable = false)
    @Enumerated(EnumType.STRING)
    private IssueStatus status = IssueStatus.ACTIVE;
}
