package com.library.libraryspringboot.vo;

import com.library.libraryspringboot.entity.Dvd;

import java.time.LocalDate;

public final class DvdVO {

    private final String id;
    private final String title;
    private final int minutes;
    private final String status;
    private final String statusLabel;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;

    public DvdVO(String id, String title, int minutes, String status, String statusLabel,
                 LocalDate borrowDate, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.minutes = minutes;
        this.status = status;
        this.statusLabel = statusLabel;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public static DvdVO from(Dvd dvd) {
        return new DvdVO(
                dvd.getId(),
                dvd.getTitle(),
                dvd.getMinutes(),
                dvd.getStatus().name(),
                dvd.getStatus().getLabel(),
                dvd.getBorrowDate(),
                dvd.getDueDate());
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getMinutes() { return minutes; }
    public String getStatus() { return status; }
    public String getStatusLabel() { return statusLabel; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return "DvdVO{id='" + id + "', title='" + title + "', minutes=" + minutes
                + ", status='" + status + "'}";
    }
}
