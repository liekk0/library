package com.library.libraryspringboot.vo;

public class ReturnResultVO {
    private final String id;
    private final String title;
    private final long overdueDays;
    private final double fine;

    public ReturnResultVO(String id, String title, long overdueDays, double fine) {
        this.id = id;
        this.title = title;
        this.overdueDays = overdueDays;
        this.fine = fine;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public long getOverdueDays() {
        return overdueDays;
    }

    public double getFine() {
        return fine;
    }

    @Override
    public String toString() {
        return "ReturnResultVO{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", overdueDays=" + overdueDays +
                ", fine=" + fine +
                '}';
    }
}
