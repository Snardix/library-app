package com.example.library.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReaderRecordDto {
    private String clientFullName;
    private LocalDate clientBirthDate;
    private String bookTitle;
    private String bookAuthor;
    private String bookIsbn;
    private LocalDateTime takenAt;

    public ReaderRecordDto(String clientFullName, LocalDate clientBirthDate,
                           String bookTitle, String bookAuthor, String bookIsbn,
                           LocalDateTime takenAt) {
        this.clientFullName = clientFullName;
        this.clientBirthDate = clientBirthDate;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookIsbn = bookIsbn;
        this.takenAt = takenAt;
    }

    public String getClientFullName() { return clientFullName; }
    public LocalDate getClientBirthDate() { return clientBirthDate; }
    public String getBookTitle() { return bookTitle; }
    public String getBookAuthor() { return bookAuthor; }
    public String getBookIsbn() { return bookIsbn; }
    public LocalDateTime getTakenAt() { return takenAt; }
}