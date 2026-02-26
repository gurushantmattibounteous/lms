package com.lms.library.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDTO {

    @NotBlank(message = "Book name is required")
    private String bookName;

    @NotBlank(message = "Genre is required")
    private String genre;

    @NotBlank(message = "Author is required")
    private String author;
}