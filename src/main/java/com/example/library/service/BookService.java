package com.example.library.service;

import com.example.library.dto.BookCreateDTO;
import com.example.library.dto.BookUpdateStockDTO;
import com.example.library.entity.Book;

public interface BookService {

    Book createBook(BookCreateDTO dto);

    Book updateBook(Long id, BookUpdateStockDTO dto);

    Book getBookById(Long id);
}