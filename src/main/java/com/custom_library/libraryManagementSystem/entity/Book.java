package com.custom_library.libraryManagementSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String title;

    private Integer pages;

    private Double sellingPrice;

    private Double buyingPrice;

    private LocalDateTime publishDate;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Author author;
}
