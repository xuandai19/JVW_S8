package com.example.library.repository;

import com.example.library.entity.BorrowTicket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowTicketRepository extends JpaRepository<BorrowTicket, Long> {
}