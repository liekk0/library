package com.library.libraryspringboot.service;

import com.library.libraryspringboot.entity.Book;
import com.library.libraryspringboot.vo.BookVO;
import com.library.libraryspringboot.vo.ReturnResultVO;

import java.util.List;

/**
 * 图书业务接口。
 */
public interface BookService {
    List<Book> list();
    Book get(String id);
    Book create(Book form);
    Book borrow(String id);
    Book renew(String id);
    ReturnResultVO giveBack(String id);
}
