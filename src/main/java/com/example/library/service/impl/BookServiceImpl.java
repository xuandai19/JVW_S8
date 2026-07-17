package com.example.library.service.impl;

import com.example.library.dto.BookCreateDTO;
import com.example.library.dto.BookUpdateStockDTO;
import com.example.library.entity.Book;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class BookServiceImpl implements BookService {

    private static final String UPLOAD_DIR = "uploads";

    @Autowired
    private BookRepository bookRepository;

    @Override
    public Book createBook(BookCreateDTO dto) {

        MultipartFile file = dto.getCoverImage();

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(
                    file.getInputStream(),
                    uploadPath.resolve(fileName),
                    StandardCopyOption.REPLACE_EXISTING
            );

        } catch (IOException e) {
            throw new RuntimeException("Không thể lưu file ảnh");
        }

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(fileName);

        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, BookUpdateStockDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách với id = " + id));

        book.setStock(dto.getStock());

        return bookRepository.save(book);
    }

    @Override
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách với id = " + id));
    }
}