package com.example.library.service.impl;

import com.example.library.entity.Book;
import com.example.library.entity.BorrowStatus;
import com.example.library.entity.BorrowTicket;
import com.example.library.exception.BookAlreadyReturnedException;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowTicketRepository;
import com.example.library.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowTicketRepository borrowTicketRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void returnBook(Long ticketId) {

        // Logic 1: Tìm phiếu mượn
        BorrowTicket ticket = borrowTicketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy phiếu mượn"));

        // Logic 2: Kiểm tra trạng thái
        if (ticket.getStatus() == BorrowStatus.RETURNED) {
            throw new BookAlreadyReturnedException("Sách này đã được trả rồi");
        }

        // Logic 3: Cập nhật phiếu mượn
        ticket.setReturnDate(LocalDate.now());
        ticket.setStatus(BorrowStatus.RETURNED);

        borrowTicketRepository.save(ticket);

        // Logic 4: Tăng số lượng sách
        Book book = bookRepository.findById(ticket.getBookId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách"));

        book.setStock(book.getStock() + 1);

        bookRepository.save(book);
    }
}