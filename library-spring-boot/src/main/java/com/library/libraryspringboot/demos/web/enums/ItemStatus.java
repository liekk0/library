package com.library.libraryspringboot.demos.web.enums;

public enum ItemStatus {
    AVAILABLE("可借"),
    BORROWED("已借出"),
    LOST("已丢失");

    private final String label;
    ItemStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
