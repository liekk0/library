package com.library.libraryspringboot.controller;

import com.library.libraryspringboot.common.Result;
import com.library.libraryspringboot.entity.Book;
import com.library.libraryspringboot.service.BookService;
import com.library.libraryspringboot.vo.BookVO;
import com.library.libraryspringboot.vo.ReturnResultVO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) { this.bookService = bookService; }

    @GetMapping
    public Result<List<BookVO>> list() {
        return Result.success(bookService.list().stream().map(BookVO::from).toList());
    }

    @GetMapping("/{id}")
    public Result<BookVO> get(@PathVariable String id) { return Result.success(BookVO.from(bookService.get(id))); }

    @PostMapping
    public Result<BookVO> create(@RequestBody Book book) {
        return Result.success(BookVO.from(bookService.create(book)));
    }

    @PostMapping("/{id}/borrow")
    public Result<BookVO> borrow(@PathVariable String id) {
        return Result.success(BookVO.from(bookService.borrow(id)));
    }

    @PostMapping("/{id}/renew")
    public Result<BookVO> renew(@PathVariable String id) {
        return Result.success(BookVO.from(bookService.renew(id)));
    }

    @PostMapping("/{id}/return")
    public Result<ReturnResultVO> giveBack(@PathVariable String id) {
        return Result.success(bookService.giveBack(id));
    }
}
