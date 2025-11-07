package com.example.BookManagement;

import com.example.BookManagement.dto.BookDTO;
import com.example.BookManagement.dto.BookResponseDTO;
import com.example.BookManagement.entity.Book;
import com.example.BookManagement.exception.BookNotFoundException;
import com.example.BookManagement.repository.BookRepository;
import com.example.BookManagement.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static sun.net.www.http.KeepAliveCache.result;

class BookServiceTest {

    @Mock
    private BookRepository repo;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private BookService service;

    private Book book;
    private BookDTO dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        book = new Book();
        book.setId(1L);
        book.setTitle("Java Basics");
        book.setAuthor("Sundar");
        book.setCategory("Programming");
        book.setPrice(499.0);

        dto = new BookDTO();
        dto.setTitle("Java Basics");
        dto.setAuthor("Sundar");
        dto.setCategory("Programming");
        dto.setPrice(499.0);
    }

    @Test
    void testGetAllBooks() {
        when(repo.findAll()).thenReturn(Arrays.asList(book));
        when(modelMapper.map(book, BookDTO.class)).thenReturn(dto);

        List<BookDTO> books = service.getAllBooks();

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Java Basics");
    }

    @Test
    void testGetBookById_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(book));
        when(modelMapper.map(book, BookDTO.class)).thenReturn(dto);

        BookDTO result = service.getBookById(1L);

        assertThat(result.getTitle()).isEqualTo("Java Basics");
    }

    @Test
    void testGetBookById_NotFound() {
        when(repo.findById(2L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> service.getBookById(2L));
    }

    @Test
    void testCreateBook() {
        when(modelMapper.map(dto, Book.class)).thenReturn(book);
        when(repo.save(book)).thenReturn(book);
        when(modelMapper.map(book, BookDTO.class)).thenReturn(dto);

        BookResponseDTO saved = service.addBook(dto);


        // ✅ Verify the response message
        assertThat(saved.getMessage()).isEqualTo("Book " + book.getId() + " added to library");

        // ✅ Verify repo.save() is called exactly once
        verify(repo, times(1)).save(book);
    }
}

