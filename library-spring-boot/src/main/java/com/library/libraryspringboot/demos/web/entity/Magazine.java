package com.library.libraryspringboot.demos.web.entity;

import java.time.YearMonth;

public class Magazine extends LibraryItem{

    private YearMonth issue; //期号

    public Magazine(String title, YearMonth issue) {
        super(title);
        if (issue == null ) {
            throw new IllegalArgumentException("期号不能为空");
        }
        this.issue = issue;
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
        return 0.5;
    }

    @Override
    public String getTypeName() {
        return "期刊";
    }

    @Override
    public String getSummary() {
        return super.getSummary() + "|" + issue;
    }

    public YearMonth getIssue() {
        return issue;
    }
}
