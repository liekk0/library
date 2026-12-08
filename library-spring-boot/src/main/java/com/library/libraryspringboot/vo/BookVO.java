package com.library.libraryspringboot.vo;

import com.library.libraryspringboot.entity.Book;

import java.time.LocalDate;

public record BookVO (String id,
                      String title,
                      String author,
                      String isbn,
                      String status,        // AVAILABLE，给程序判断
                      String statusLabel,   // 可借，给人看
                      LocalDate borrowDate,
                      LocalDate dueDate,
                      int renewCount) {
    public static BookVO from(Book book) {
        return new  BookVO(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getStatus().name(),
                book.getStatus().getLabel(),
                book.getBorrowDate(),
                book.getDueDate(),
                book.getRenewCount());
    }
}
