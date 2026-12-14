package com.library.libraryspringboot.service;

import com.library.libraryspringboot.entity.Book;
import com.library.libraryspringboot.entity.ItemStatus;
import com.library.libraryspringboot.error.NotFoundException;
import com.library.libraryspringboot.mapper.BookMapper;
import com.library.libraryspringboot.service.impl.BookServiceImpl;
import com.library.libraryspringboot.vo.ReturnResultVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("BookService 业务逻辑（Mapper 用 Mock）")
class BookServiceImplTest {

    @Mock
    private BookMapper bookMapper;

    private BookServiceImpl bookService;

    @BeforeEach
    void setUp() {
        bookService = new BookServiceImpl(bookMapper);
    }

    private Book availableBook() {
        Book book = new Book("Java核心技术", "Horstmann");
        book.setId("BK0001");
        return book;
    }

    @Test
    @DisplayName("create：生成编号、trim 字段、补默认 ISBN、初始状态可借")
    void create() {
        when(bookMapper.nextId()).thenReturn("BK0009");
        Book form = new Book();
        form.setTitle("  算法导论 ");
        form.setAuthor(" CLRS ");

        Book created = bookService.create(form);

        assertEquals("BK0009", created.getId());
        assertEquals("算法导论", created.getTitle());
        assertEquals("CLRS", created.getAuthor());
        assertEquals("未知", created.getIsbn());
        assertEquals(ItemStatus.AVAILABLE, created.getStatus());
        verify(bookMapper).insert(form);
    }

    @Test
    @DisplayName("create：书名为空抛异常，不访问数据库")
    void createBlankTitle() {
        Book form = new Book();
        form.setAuthor("CLRS");

        assertThrows(IllegalArgumentException.class, () -> bookService.create(form));
        verifyNoInteractions(bookMapper);
    }

    @Test
    @DisplayName("get：不存在抛 NotFoundException")
    void getMissing() {
        when(bookMapper.findById("BK9999")).thenReturn(null);

        assertThrows(NotFoundException.class, () -> bookService.get("BK9999"));
    }

    @Test
    @DisplayName("borrow：状态变为已借出，应还日期为30天后")
    void borrow() {
        Book book = availableBook();
        when(bookMapper.findById("BK0001")).thenReturn(book);

        Book borrowed = bookService.borrow("BK0001");

        assertEquals(ItemStatus.BORROWED, borrowed.getStatus());
        assertEquals(borrowed.getBorrowDate().plusDays(30), borrowed.getDueDate());
        verify(bookMapper).update(book);
    }

    @Test
    @DisplayName("giveBack：计算逾期罚金，清空日期并重置续借次数")
    void giveBackWithFine() {
        Book book = availableBook();
        LocalDate today = LocalDate.now();
        book.setStatus(ItemStatus.BORROWED);
        book.setBorrowDate(today.minusDays(32));
        book.setDueDate(today.minusDays(2));
        book.setRenewCount(2);
        when(bookMapper.findById("BK0001")).thenReturn(book);

        ReturnResultVO result = bookService.giveBack("BK0001");

        assertEquals(2, result.getOverdueDays());
        assertEquals(0.4, result.getFine(), 0.0001);
        assertEquals(ItemStatus.AVAILABLE, book.getStatus());
        assertNull(book.getDueDate());
        assertEquals(0, book.getRenewCount());
        verify(bookMapper).update(book);
    }

    @Test
    @DisplayName("renew：成功续借延长15天并累加次数")
    void renew() {
        Book book = availableBook();
        book.setStatus(ItemStatus.BORROWED);
        book.setBorrowDate(LocalDate.now());
        book.setDueDate(LocalDate.now().plusDays(5));
        when(bookMapper.findById("BK0001")).thenReturn(book);

        Book renewed = bookService.renew("BK0001");

        assertEquals(1, renewed.getRenewCount());
        assertEquals(LocalDate.now().plusDays(20), renewed.getDueDate());
        verify(bookMapper).update(book);
    }
}
