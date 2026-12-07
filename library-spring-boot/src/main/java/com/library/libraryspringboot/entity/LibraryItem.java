package com.library.libraryspringboot.entity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public abstract class LibraryItem {

    private static int totalCount = 0;

    private static int bookSeq = 0;
    private static int magazineSeq = 0;
    private static int dvdSeq = 0;

    private String id;
    private String title;
    private ItemStatus status;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    protected LibraryItem() {}
    protected LibraryItem(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        this.title = title.trim();
        this.status = ItemStatus.AVAILABLE;
        this.id = generateId();
        totalCount++;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    private String generateId() {
        String prefix = getIdPrefix();
        int seq;
        switch (prefix) {
            case "BK" -> seq = ++bookSeq;
            case "MG" -> seq = ++magazineSeq;
            case "DV" -> seq = ++dvdSeq;
            default -> throw new IllegalArgumentException("未知类型前缀: " + prefix);
        }
        return prefix + String.format(Locale.ROOT, "%04d", seq);
    }

    protected abstract String getIdPrefix();

    public abstract int getBorrowDays();

    public abstract double getFinePerDay();

    public abstract String getTypeName();

    public void borrow(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("借出日期不能为空");
        }
        if (status != ItemStatus.AVAILABLE) {
            throw new IllegalArgumentException(
                    getTypeName() + "《" + title + "》当前状态为"
                            + status.getLabel() + "，无法借出");
        }
        this.borrowDate = date;
        this.dueDate = date.plusDays(getBorrowDays());
        this.status = ItemStatus.BORROWED;
    }

    public double giveBack(LocalDate today) {
        if (status != ItemStatus.BORROWED) {
            throw new IllegalArgumentException("该物品未处于借出状态，无法归还");
        }
        double fine = calculateFine(today);
        this.status = ItemStatus.AVAILABLE;
        this.borrowDate = null;
        this.dueDate = null;
        return fine;
    }

    public boolean isOverdue(LocalDate today) {
        if (status != ItemStatus.BORROWED || dueDate == null || today == null) {
            return false;
        }
        return today.isAfter(dueDate);
    }

    public long getOverdueDays(LocalDate today) {
        if (!isOverdue(today)) {
            return 0;
        }
        return ChronoUnit.DAYS.between(dueDate, today);
    }

    public double calculateFine(LocalDate today) {
        return getOverdueDays(today) * getFinePerDay();
    }

    public String getSummary() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(id)
                .append(" [").append(getTypeName()).append("] ")
                .append(title)
                .append(" | ").append(status.getLabel());
        if (dueDate != null) {
            sb.append(" | 应还 ").append(dueDate);
        }
        return sb.toString();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        this.title = title.trim();
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("状态不能为空");
        }
        this.status = status;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public static int getTotalCount() {
        return totalCount;
    }

    static void resetCounters() {
        totalCount = 0;
        bookSeq = 0;
        magazineSeq = 0;
        dvdSeq = 0;
    }

    @Override
    public String toString() {
        return getSummary();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LibraryItem other = (LibraryItem) o;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
