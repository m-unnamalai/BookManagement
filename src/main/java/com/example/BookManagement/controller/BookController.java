package com.example.BookManagement.controller;

import com.example.BookManagement.dto.BookDTO;
import com.example.BookManagement.dto.BookResponseDTO;
import com.example.BookManagement.entity.Book;
import com.example.BookManagement.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping("/addBook")
    public ResponseEntity<BookResponseDTO> addBook(@Valid @RequestBody BookDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addBook(dto));
    }

    @GetMapping("/{id}")
    public BookDTO getBook(@PathVariable Long id) {
        return service.getBookById(id);
    }

    @GetMapping
    public List<BookDTO> getAllBooks() {
        return service.getAllBooks();
    }


//    @PutMapping("/{id}")
//    public BookDTO updateBook(@PathVariable Long id, @Valid @RequestBody BookDTO dto) {
//        return service.updateBook(id, dto);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
//        service.deleteBook(id);
//        return ResponseEntity.ok("Book deleted successfully");
//    }


}
