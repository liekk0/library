package com.library.libraryspringboot.entity;

public class Magazine extends LibraryItem {

    /** 期号，格式 yyyy-MM，例如 2026-11（对应表字段 CHAR(7)） */
    private String issue;

    public Magazine() {
    }

    public Magazine(String title, String issue) {
        super(title);
        if (issue == null || issue.isBlank()) {
            throw new IllegalArgumentException("期号不能为空");
        }
        this.issue = issue.trim();
    }

    @Override
    protected String getIdPrefix() {
        return "MG";
    }

    @Override
    public int getBorrowDays() {
        return 7;
    }

    @Override
    public double getFinePerDay() {
        return 0.50;
    }

    @Override
    public String getTypeName() {
        return "期刊";
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | " + issue;
    }

    public String getIssue() {
        return issue;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }
}
