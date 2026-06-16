package com.custom_library.libraryManagementSystem.controller;

import com.custom_library.libraryManagementSystem.dto.AuthorDto;
import com.custom_library.libraryManagementSystem.dto.BookDto;
import com.custom_library.libraryManagementSystem.entity.Book;
import com.custom_library.libraryManagementSystem.service.AuthorService;
import com.custom_library.libraryManagementSystem.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public List<BookDto> getAllBooks(){
        return bookService.getAllBooks();
    }

    @GetMapping("/{bookId}")
    public BookDto getBookById(@PathVariable Long bookId){
        return bookService.getBookById(bookId);
    }

    @PostMapping("/{authorId}")
    public BookDto createBook(@PathVariable Long authorId, @RequestBody Book book){
        return bookService.createBook(authorId,book);
    }

    @PutMapping("/{bookId}/{authorId}")
    public BookDto updateCompleteBook(@PathVariable Long bookId, @PathVariable Long authorId, @RequestBody Book book){
        return bookService.updateCompleteBook(bookId, authorId, book);
    }

    @DeleteMapping("/{bookId}")
    public void removeBook(@PathVariable Long bookId){
        bookService.removeBook(bookId);
    }

    @GetMapping("/name")
    public BookDto getBookByTitle(@RequestParam String title){
        return bookService.findBookByTitle(title);
    }

    @GetMapping("/afterPublish/{publishDate}")
    public List<BookDto> getBooksPublishedAfter(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS") LocalDateTime publishDate){
        return bookService.getBooksPublishedAfterDate(publishDate);
    }
}
