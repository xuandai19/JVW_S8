package com.example.library.controller;

import com.example.library.dto.BorrowCreateDTO;
import com.example.library.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping
    public String createBorrow(@Valid @RequestBody BorrowCreateDTO dto) {

        return "Tạo phiếu mượn thành công";
    }

    @PatchMapping("/{id}/return")
    public String returnBook(@PathVariable Long id) {

        borrowService.returnBook(id);

        return "Trả sách thành công";
    }
}