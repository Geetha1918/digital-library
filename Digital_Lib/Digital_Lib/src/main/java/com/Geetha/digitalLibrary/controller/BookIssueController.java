package com.Geetha.digitalLibrary.controller;


import com.Geetha.digitalLibrary.dto.BookIssueDTO;
import com.Geetha.digitalLibrary.dto.BookStatsDTO;
import com.Geetha.digitalLibrary.service.BookIssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book-issues")
@RequiredArgsConstructor
public class BookIssueController {
    private final BookIssueService bookIssueService;


    @PostMapping("/issue")
    public ResponseEntity<BookIssueDTO> issueBook(@RequestParam Long userId, @RequestParam Long bookId)
    {
        return ResponseEntity.ok(bookIssueService.issueBook(userId,bookId));
    }

    @PutMapping("/return/{issueId}")
    public ResponseEntity<BookIssueDTO> returnBook(@PathVariable Long issueId){
        return ResponseEntity.ok(bookIssueService.returnBook(issueId));
    }

    @PutMapping("/lost/{issueId}")
    public ResponseEntity<BookIssueDTO> markBookAsLost(@PathVariable Long issueId){
        return ResponseEntity.ok(bookIssueService.markBookAsLost(issueId));
    }

    @GetMapping("/active/{userId}")
    public ResponseEntity<List<BookIssueDTO>> getActiveIssueByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(bookIssueService.getActiveIssueByUser(userId));
    }

    @GetMapping("/top")
    public List<BookStatsDTO> getTopIssuedBooks(@RequestParam(defaultValue = "10") int limit) {
        return bookIssueService.getTopIssuedBooks(limit);
    }

}
