package com.library.libraryspringboot.vo;

import com.library.libraryspringboot.entity.Magazine;

import java.time.LocalDate;

public final class MagazineVO {

    private final String id;
    private final String title;
    private final String issue;
    private final String status;
    private final String statusLabel;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;

    public MagazineVO(String id, String title, String issue, String status, String statusLabel,
                      LocalDate borrowDate, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.issue = issue;
        this.status = status;
        this.statusLabel = statusLabel;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public static MagazineVO from(Magazine magazine) {
        return new MagazineVO(
                magazine.getId(),
                magazine.getTitle(),
                magazine.getIssue(),
                magazine.getStatus().name(),
                magazine.getStatus().getLabel(),
                magazine.getBorrowDate(),
                magazine.getDueDate());
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getIssue() { return issue; }
    public String getStatus() { return status; }
    public String getStatusLabel() { return statusLabel; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return "MagazineVO{id='" + id + "', title='" + title + "', issue='" + issue
                + "', status='" + status + "'}";
    }
}
