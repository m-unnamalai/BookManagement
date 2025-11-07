package com.example.BookManagement.service;

import com.example.BookManagement.dto.BookDTO;
import com.example.BookManagement.dto.BookResponseDTO;
import com.example.BookManagement.entity.Book;
import com.example.BookManagement.exception.BookNotFoundException;
import com.example.BookManagement.repository.BookRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    @Autowired
    private ModelMapper modelMapper;

    public BookResponseDTO addBook(BookDTO dto) {

        Book book = new Book();
        convertToEntity(dto);

        Book savedBook = repo.save(book);
        BookResponseDTO response = new BookResponseDTO();
        response.setMessage("Book"+ savedBook.getId() +" added to library");

        return response;
    }

    public BookDTO getBookById(Long id) {

        Book book = repo.findById(id)
                    .orElseThrow(() -> new BookNotFoundException("Book not found with ID: " + id));

        return convertToDTO(book);
    }

    private BookDTO convertToDTO(Book book) {
        return modelMapper.map(book, BookDTO.class);
    }
    private Book convertToEntity(BookDTO dto) {
        return modelMapper.map(dto, Book.class);
    }

    public List<BookDTO> getAllBooks() {

        return repo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

    }
}
