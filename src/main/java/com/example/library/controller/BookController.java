package com.example.library.controller;

import com.example.library.dto.BookUpdateStockDTO;
import com.example.library.entity.Book;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PatchMapping("/update/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto) {

        return bookService.updateBook(id, dto);
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }
}