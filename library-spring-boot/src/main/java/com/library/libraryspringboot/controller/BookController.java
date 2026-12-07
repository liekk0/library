package com.library.libraryspringboot.controller;

import com.library.libraryspringboot.entity.Book;
import com.library.libraryspringboot.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) { this.bookService = bookService; }

    @GetMapping
    public List<Book> list() { return bookService.list(); }

    @GetMapping("/{id}")
    public Book get(@PathVariable String id) { return bookService.get(id); }

    @PostMapping
    public Book create(@RequestBody Book book) {
        return bookService.create(book);
    }
}
