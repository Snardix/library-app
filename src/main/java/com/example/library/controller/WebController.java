package com.example.library.controller;

import com.example.library.entity.Book;
import com.example.library.entity.Client;
import com.example.library.service.BookService;
import com.example.library.service.ClientService;
import com.example.library.service.ReadingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {
    private final BookService bookService;
    private final ClientService clientService;
    private final ReadingService readingService;

    public WebController(BookService bookService, ClientService clientService, ReadingService readingService) {
        this.bookService = bookService;
        this.clientService = clientService;
        this.readingService = readingService;
    }

    // Главная страница
    @GetMapping("/")
    public String index(Model model,
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "10") int size) {

        var bookPage = bookService.findPaginated(page, size);
        model.addAttribute("bookPage", bookPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", bookPage.getTotalPages());

        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("newBook", new Book());
        model.addAttribute("newClient", new Client());
        return "index";
    }


    // Работа с книгами
    @PostMapping("/books/add")
    public String addBook(@ModelAttribute("newBook") Book book) {
        bookService.save(book);
        return "redirect:/";
    }

    @GetMapping("/books/edit/{id}")
    public String editBookForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        return "edit_book";
    }

    @PostMapping("/books/edit")
    public String editBook(@ModelAttribute Book book) {
        bookService.save(book);
        return "redirect:/";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/";
    }

    //Работа с клиентами
    @PostMapping("/clients/add")
    public String addClient(@ModelAttribute("newClient") Client client) {
        clientService.save(client);
        return "redirect:/";
    }

    @GetMapping("/clients/edit/{id}")
    public String editClientForm(@PathVariable Long id, Model model) {
        model.addAttribute("client", clientService.findById(id));
        return "edit_client";
    }

    @PostMapping("/clients/edit")
    public String editClient(@ModelAttribute Client client) {
        clientService.save(client);
        return "redirect:/";
    }

    @GetMapping("/clients/delete/{id}")
    public String deleteClient(@PathVariable Long id) {
        clientService.delete(id);
        return "redirect:/";
    }

    //Взятие книги на прочтение
    @PostMapping("/readings/add")
    public String takeBook(@RequestParam Long clientId, @RequestParam Long bookId) {
        Client c = clientService.findById(clientId);
        Book b = bookService.findById(bookId);
        if (c != null && b != null) {
            readingService.create(c, b);
        }
        return "redirect:/readings";
    }

    @GetMapping("/readings")
    public String readings(Model model) {
        model.addAttribute("records", readingService.getAllReaderRecords());
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("clients", clientService.findAll());
        return "readings";
    }
}
