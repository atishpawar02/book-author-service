package com.custom_library.libraryManagementSystem.service;

import com.custom_library.libraryManagementSystem.dto.AuthorDto;
import com.custom_library.libraryManagementSystem.entity.Author;
import com.custom_library.libraryManagementSystem.repository.AuthorRepository;
import com.custom_library.libraryManagementSystem.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;
    private final BookRepository bookRepository;

    public List<AuthorDto> getAllAuthors(){
        List<Author> author = authorRepository.findAll();
        return author.stream()
                .map(authorTemp-> modelMapper.map(authorTemp, AuthorDto.class))
                .collect(Collectors.toList());
    }

    public AuthorDto getAuthorById(Long authorId){
        Author author = authorRepository.findById(authorId).orElseThrow();
        return modelMapper.map(author, AuthorDto.class);
    }

    public AuthorDto createAuthor(Author author){
        Author author1 = authorRepository.save(author);
        return modelMapper.map(author1, AuthorDto.class);
    }

    public AuthorDto updateCompleteAuthor(Long authorId, Author author){
        Author authorExist = authorRepository.findById(authorId).orElseThrow();
        author.setId(authorId);
        Author savedAuthor = authorRepository.save(author);
        return modelMapper.map(savedAuthor, AuthorDto.class);
    }

    public void removeAuthor(Long authorId) {
        boolean author = authorRepository.existsById(authorId);
        if (author) {

            authorRepository.deleteById(authorId);
        }
    }

}
