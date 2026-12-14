package com.library.libraryspringboot.entity;

public class Dvd extends LibraryItem {

    private int minutes;

    public Dvd() {
    }

    public Dvd(String title, int minutes) {
        super(title);
        if (minutes <= 0) {
            throw new IllegalArgumentException("时长必须大于0");
        }
        this.minutes = minutes;
    }

    @Override
    protected String getIdPrefix() {
        return "DV";
    }

    @Override
    public int getBorrowDays() {
        return 3;
    }

    @Override
    public double getFinePerDay() {
        return 1.00;
    }

    @Override
    public String getTypeName() {
        return "光盘";
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | " + minutes + "分钟";
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }
}
