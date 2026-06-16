package com.custom_library.libraryManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDto {

    private Long id;
    private String title;
    private Integer pages;
    private Double sellingPrice;
    private String author;
    private LocalDateTime publishDate;
}
