package com.library.libraryspringboot.entity;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("馆藏实体业务规则")
class LibraryItemTest {

    private static final LocalDate BORROW_DAY = LocalDate.of(2026, 7, 1);

    private Book book;
    private Magazine magazine;
    private Dvd dvd;

    @BeforeEach
    void setUp() {
        LibraryItem.resetCounters();
        book = new Book("Java核心技术", "Horstmann");
        magazine = new Magazine("读者", "2026-07");
        dvd = new Dvd("肖申克的救赎", 142);
    }

    @Test
    @DisplayName("编号按类型前缀生成")
    void idPrefix() {
        assertEquals("BK0001", book.getId());
        assertEquals("MG0001", magazine.getId());
        assertEquals("DV0001", dvd.getId());
    }

    @Test
    @DisplayName("借期按类型不同：图书30天、期刊7天、光盘3天")
    void borrowDays() {
        book.borrow(BORROW_DAY);
        magazine.borrow(BORROW_DAY);
        dvd.borrow(BORROW_DAY);

        assertAll(
                () -> assertEquals(LocalDate.of(2026, 7, 31), book.getDueDate()),
                () -> assertEquals(LocalDate.of(2026, 7, 8), magazine.getDueDate()),
                () -> assertEquals(LocalDate.of(2026, 7, 4), dvd.getDueDate())
        );
    }

    @Test
    @DisplayName("重复借出抛异常")
    void borrowTwice() {
        book.borrow(BORROW_DAY);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> book.borrow(BORROW_DAY));
        assertTrue(e.getMessage().contains("无法借出"));
    }

    @Test
    @DisplayName("按时归还：状态恢复、日期清空、罚金为0")
    void giveBackOnTime() {
        book.borrow(BORROW_DAY);
        double fine = book.giveBack(LocalDate.of(2026, 7, 10));

        assertEquals(0.0, fine, 0.001);
        assertEquals(ItemStatus.AVAILABLE, book.getStatus());
        assertNull(book.getBorrowDate());
        assertNull(book.getDueDate());
    }

    @Test
    @DisplayName("未借出就归还抛异常")
    void giveBackNotBorrowed() {
        assertThrows(IllegalArgumentException.class,
                () -> book.giveBack(LocalDate.of(2026, 7, 10)));
    }

    @Test
    @DisplayName("逾期罚金：光盘逾期22天 = 22元")
    void overdueFine() {
        dvd.borrow(BORROW_DAY);
        LocalDate today = LocalDate.of(2026, 7, 26);

        assertAll(
                () -> assertTrue(dvd.isOverdue(today)),
                () -> assertEquals(22, dvd.getOverdueDays(today)),
                () -> assertEquals(22.0, dvd.calculateFine(today), 0.001)
        );
    }

    @Test
    @DisplayName("应还当天不算逾期，次日开始计费")
    void overdueBoundary() {
        dvd.borrow(BORROW_DAY);   // 应还 2026-07-04

        assertFalse(dvd.isOverdue(LocalDate.of(2026, 7, 4)));
        assertEquals(0, dvd.getOverdueDays(LocalDate.of(2026, 7, 4)));
        assertEquals(1, dvd.getOverdueDays(LocalDate.of(2026, 7, 5)));
    }

    @Test
    @DisplayName("图书续借：延长15天、次数上限2次")
    void renewLimit() {
        book.borrow(BORROW_DAY);

        LocalDate today = LocalDate.of(2026, 7, 10);
        assertTrue(book.renew(today));
        assertEquals(LocalDate.of(2026, 8, 15), book.getDueDate());
        assertEquals(1, book.getRenewCount());
        assertTrue(book.renew(today));
        assertFalse(book.renew(today));   // 第3次失败
        assertEquals(2, book.getRenewCount());
    }

    @Test
    @DisplayName("未借出或已逾期不能续借")
    void renewInvalidState() {
        assertFalse(book.renew(LocalDate.of(2026, 7, 10)));   // 未借出

        book.borrow(BORROW_DAY);
        assertFalse(book.renew(LocalDate.of(2026, 9, 1)));    // 已逾期
    }

    @Test
    @DisplayName("期刊、光盘不具备续借能力")
    void notRenewable() {
        assertFalse(magazine instanceof Renewable);
        assertFalse(dvd instanceof Renewable);
        assertTrue(book instanceof Renewable);
    }

    @Test
    @DisplayName("构造参数校验")
    void validation() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new Book("  ", "作者")),
                () -> assertThrows(IllegalArgumentException.class, () -> new Book("书名", "")),
                () -> assertThrows(IllegalArgumentException.class, () -> new Magazine("期刊", "")),
                () -> assertThrows(IllegalArgumentException.class, () -> new Dvd("光盘", 0))
        );
    }

    @AfterEach
    void tearDown() {
        LibraryItem.resetCounters();
    }
}
