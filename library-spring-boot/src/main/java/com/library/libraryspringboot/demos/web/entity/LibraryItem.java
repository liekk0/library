package com.library.libraryspringboot.demos.web.entity;

import com.library.libraryspringboot.demos.web.enums.ItemStatus;

import java.time.LocalDate;

public abstract class LibraryItem {

    private static int totalCount = 0;

    private static int bookSeq = 0;

    private static int magazineSeq = 0;

    private static int dvdSeq = 0;

    private final String id;

    private String title;
    private ItemStatus status;
    private LocalDate borrowDate;     // 借出日期，未借出时为 null
    private LocalDate dueDate;        // 应还日期，未借出时为 null

    protected LibraryItem(String title) {
        if ( title == null || title.isBlank()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        this.title= title.trim();
        this.status =ItemStatus.AVAILABLE;
        this.id = generateId();
    }

    private String generateId(){
        String prefix = getIdPrefix();
        return "";
    }

    /**
     * 摘要，子类可以重写追加自己的信息
     */
    public String getSummary() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(id)
                .append("[").append(getTypeName()).append("]")
                .append(title)
                .append("|").append(status.getLabel());
                if (dueDate != null) {
                    sb.append("应还").append(dueDate);
                }
                return sb.toString();
    }

    /**
     * 编号前缀
     * @return
     */
    protected abstract String getIdPrefix();

    /**
     * 可借天数
     */
    public abstract int getBorrowDays();

    /**
     * 每日逾期罚金
     */
    public abstract double getFinePerDay();

    /**
     * 类型中文名
     */
    public abstract String getTypeName();
}
