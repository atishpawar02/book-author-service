package com.custom_library.libraryManagementSystem.repository;

import com.custom_library.libraryManagementSystem.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT p from Book p WHERE p.title = :title")
    Book findBookByTitle(String title);

    @Query("SELECT p from Book p WHERE p.publishDate > :publishDate")
    List<Book> findBookAfterPublishedDate(LocalDateTime publishDate);

}