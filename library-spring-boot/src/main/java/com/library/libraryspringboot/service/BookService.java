package com.library.libraryspringboot.service;

import com.library.libraryspringboot.entity.Book;

import java.util.List;

/**
 * 图书业务接口。
 */
public interface BookService {
    List<Book> list();
    Book get(String id);
    Book create(Book form);
}
