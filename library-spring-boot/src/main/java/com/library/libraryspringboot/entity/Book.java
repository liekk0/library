package com.library.libraryspringboot.entity;

import java.time.LocalDate;

public class Book extends LibraryItem implements Renewable {

    private String author;
    private String isbn;
    private int renewCount = 0;

    public Book(String title, String author, String isbn) {
        super(title);
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("作者不能为空");
        }
        this.author = author.trim();
        this.isbn = isbn;
    }

    public Book() {}

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setRenewCount(int renewCount) {
        this.renewCount = renewCount;
    }

    public Book(String title, String author) {
        this(title, author, "未知");
    }

    @Override
    protected String getIdPrefix() {
        return "BK";
    }

    @Override
    public int getBorrowDays() {
        return 30;
    }

    @Override
    public double getFinePerDay() {
        return 0.20;
    }

    @Override
    public String getTypeName() {
        return "图书";
    }

    @Override
    public boolean renew(LocalDate today) {
        if (getStatus() != ItemStatus.BORROWED) {
            return false;
        }
        if (isOverdue(today)) {
            return false;
        }
        if (renewCount >= MAX_RENEW_TIMES) {
            return false;
        }
        setDueDate(getDueDate().plusDays(RENEW_DAYS));
        renewCount++;
        return true;
    }

    @Override
    public int getRenewCount() {
        return renewCount;
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | 作者：" + author;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }
}
