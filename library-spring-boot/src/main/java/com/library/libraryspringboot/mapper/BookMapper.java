package com.library.libraryspringboot.mapper;

import com.library.libraryspringboot.entity.Book;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 图书表的数据访问接口。
 * <p>
 * 接口没有实现类，MyBatis 会在启动时用动态代理生成实现，
 * SQL 通过注解（或 XML）提供。
 */
@Mapper
public interface BookMapper {

    @Insert("INSERT INTO book(id, title, author, isbn, status, borrow_date, due_date, renew_count)" +
    "VALUES(#{id},#{title},#{author},#{isbn},#{status},#{borrowDate},#{dueDate},#{renewCount})")
    int insert(Book book);

    @Select("SELECT * FROM book ORDER BY id")
    List<Book> findAll();

    @Select("SELECT * FROM book WHERE id = #{id}")
    Book findById(String id);

    @Select("SELECT COALESCE(CONCAT('BK', LPAD(MAX(CAST(SUBSTRING(id, 3) AS UNSIGNED)) + 1, 4, '0')), 'BK0001') FROM book")
    String nextId();

    @Update("UPDATE book SET title=#{title}, author=#{author}, isbn=#{isbn}, status=#{status}, " +
            "borrow_date=#{borrowDate}, due_date=#{dueDate}, renew_count=#{renewCount} WHERE id=#{id}")
    int update(Book book);
}
