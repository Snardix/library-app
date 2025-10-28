package com.example.library.controller;

import com.example.library.entity.Book;
import com.example.library.entity.Client;
import com.example.library.entity.Reading;
import com.example.library.service.BookService;
import com.example.library.service.ClientService;
import com.example.library.service.ReadingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {
    private final ReadingService readingService;
    private final BookService bookService;
    private final ClientService clientService;

    public ReadingController(ReadingService readingService, BookService bookService, ClientService clientService) {
        this.readingService = readingService;
        this.bookService = bookService;
        this.clientService = clientService;
    }

    @PostMapping
    public Reading takeBook(@RequestParam Long clientId, @RequestParam Long bookId) {
        Client c = clientService.findById(clientId);
        Book b = bookService.findById(bookId);
        if (c == null || b == null) return null;
        return readingService.create(c, b);
    }
}