package com.custom_library.libraryManagementSystem.config;

import com.custom_library.libraryManagementSystem.dto.BookDto;
import com.custom_library.libraryManagementSystem.entity.Book;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelConfig {

    @Bean
    public ModelMapper getModelMapper(){

        ModelMapper modelMapper = new ModelMapper();

        modelMapper.typeMap(Book.class, BookDto.class)
                .addMapping(book -> book.getAuthor().getName(), BookDto::setAuthor);

        return modelMapper;
    }
}
