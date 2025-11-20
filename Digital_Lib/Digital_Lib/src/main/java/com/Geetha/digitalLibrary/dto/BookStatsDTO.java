package com.Geetha.digitalLibrary.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookStatsDTO {
private String bookName;
private String author;
private Long issueCount;
}
