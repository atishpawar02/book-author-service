package com.custom_library.libraryManagementSystem.service;

import com.custom_library.libraryManagementSystem.dto.BookDto;
import com.custom_library.libraryManagementSystem.entity.Author;
import com.custom_library.libraryManagementSystem.entity.Book;
import com.custom_library.libraryManagementSystem.repository.AuthorRepository;
import com.custom_library.libraryManagementSystem.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;
    private final AuthorRepository authorRepository;

    public List<BookDto> getAllBooks(){
        List<Book> books = bookRepository.findAll();
        return books.stream()
                .map(bookTemp-> modelMapper.map(bookTemp, BookDto.class))
                .collect(Collectors.toList());
    }

    public BookDto getBookById(Long bookId){
        Book book = bookRepository.findById(bookId).orElseThrow();
        return modelMapper.map(book, BookDto.class);
    }

    public BookDto createBook(Long authorId, Book book){
        Author author = authorRepository.findById(authorId).orElseThrow();
        book.setAuthor(author);
        bookRepository.save(book);
        return modelMapper.map(book, BookDto.class);
    }

    public BookDto updateCompleteBook(Long bookId, Long authorId, Book book){
        Book bookExist = bookRepository.findById(bookId).orElseThrow();
        Author authorExist = authorRepository.findById(authorId).orElseThrow();
        book.setId(bookId);
        book.setAuthor(authorExist);
        Book updatedBook = bookRepository.save(book);
        return modelMapper.map(updatedBook, BookDto.class);

    }

    @Transactional
    public void removeBook(Long bookId) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        Author author = book.getAuthor();
        author.getBooks().remove(book); // prevent re-insert
        bookRepository.delete(book);
    }

    public BookDto findBookByTitle(String title){
         Book book = bookRepository.findBookByTitle(title);
         return modelMapper.map(book, BookDto.class);
    }

    public List<BookDto> getBooksPublishedAfterDate(LocalDateTime publishDate){
        List<Book> books = bookRepository.findBookAfterPublishedDate(publishDate);
        return books.stream()
                .map(booksTemp-> modelMapper.map(booksTemp, BookDto.class))
                .collect(Collectors.toList());
    }
}
