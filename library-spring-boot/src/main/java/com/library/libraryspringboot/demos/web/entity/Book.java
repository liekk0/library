package com.library.libraryspringboot.demos.web.entity;

import java.time.LocalDate;

public class Book extends LibraryItem implements Renewable{
    private String author;
    private String isbn;
    private int renewCount = 0;

    public Book(String title, String author, String isbn) {
        super(title);
        if ( author == null || author.isBlank()) {
            throw new IllegalArgumentException("作者不能为空");
        }
        this.author = author.trim();
        this.isbn = isbn;
    }

    public  Book(String title, String author) {
        this(title,author,"未知");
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
        return false;
    }

    @Override
    public int getRenewCount() {
        return 0;
    }

    @Override
    public int getRemainingRenewTimes() {
        return Renewable.super.getRemainingRenewTimes();
    }
}
