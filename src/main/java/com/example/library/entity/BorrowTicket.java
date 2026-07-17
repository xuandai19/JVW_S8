package com.example.library.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "borrow_tickets")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BorrowTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private Long bookId;

    @Enumerated(EnumType.STRING)
    private BorrowStatus status;

    private LocalDate returnDate;
}