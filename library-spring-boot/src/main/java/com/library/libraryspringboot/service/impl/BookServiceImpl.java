package com.library.libraryspringboot.service.impl;

import com.library.libraryspringboot.entity.Book;
import com.library.libraryspringboot.entity.ItemStatus;
import com.library.libraryspringboot.mapper.BookMapper;
import com.library.libraryspringboot.service.BookService;
import org.springframework.stereotype.Service;
import com.library.libraryspringboot.error.NotFoundException;

import java.util.List;

/**
 * 图书业务实现。
 * <p>
 * 具体方法等 Book 实体和 BookMapper 的增删改查补全后再加。
 */
@Service
public class BookServiceImpl implements BookService {

    private final BookMapper bookMapper;

    public BookServiceImpl(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }
    @Override
    public List<Book> list() {
        return bookMapper.findAll();
    }

    @Override
    public Book get(String id) {
        Book book = bookMapper.findById(id);
        if (book == null) throw new NotFoundException("图书不存在:" + id);
        return book;
    }

    @Override
    public Book create(Book form) {
        String title = form.getTitle();
        String author = form.getAuthor();
        if (title == null || title.isBlank()) throw new IllegalArgumentException("书名不能为空");
        if (author == null || author.isBlank()) throw new IllegalArgumentException("作者不能为空");
        form.setId(bookMapper.nextId());
        form.setTitle(title.trim());
        form.setAuthor(author.trim());
        form.setIsbn(form.getIsbn() == null || form.getIsbn().isBlank() ? "未知" : form.getIsbn());
        form.setStatus(ItemStatus.AVAILABLE);
        form.setRenewCount(0);
        bookMapper.insert(form);
        return form;
    }
}
