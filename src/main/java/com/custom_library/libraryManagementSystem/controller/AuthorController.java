package com.custom_library.libraryManagementSystem.controller;

import com.custom_library.libraryManagementSystem.dto.AuthorDto;
import com.custom_library.libraryManagementSystem.entity.Author;
import com.custom_library.libraryManagementSystem.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping
    public List<AuthorDto> getAllAuthors(){
        return authorService.getAllAuthors();
    }

    @GetMapping("/{authorId}")
    public AuthorDto getAuthorById(@PathVariable Long authorId){
        return authorService.getAuthorById(authorId);
    }

    @PostMapping
    public AuthorDto createAuthor(@RequestBody Author author){
        return authorService.createAuthor(author);
    }

    @PutMapping("/{authorId}")
    public AuthorDto updateCompleteAuthor(@PathVariable Long authorId, @RequestBody Author author){
        return authorService.updateCompleteAuthor(authorId, author);
    }

    @DeleteMapping("/{authorId}")
    public void removeAuthor(@PathVariable Long authorId){
        authorService.removeAuthor(authorId);
    }
}
