package com.library.libraryspringboot.mapper;

import com.library.libraryspringboot.entity.Magazine;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface MagazineMapper {

    @Insert("INSERT INTO magazine(id, title, issue, status, borrow_date, due_date)" +
            "VALUES(#{id}, #{title}, #{issue}, #{status}, #{borrowDate}, #{dueDate})")
    int insert(Magazine magazine);

    @Select("SELECT * FROM magazine ORDER BY id")
    List<Magazine> findAll();

    @Select("SELECT * FROM magazine WHERE id = #{id}")
    Magazine findById(String id);

    @Select("SELECT COALESCE(CONCAT('MG', LPAD(MAX(CAST(SUBSTRING(id, 3) AS UNSIGNED)) + 1, 4, '0')), 'MG0001') FROM magazine")
    String nextId();

    @Update("UPDATE magazine SET title=#{title}, issue=#{issue}, status=#{status}, " +
            "borrow_date=#{borrowDate}, due_date=#{dueDate} WHERE id=#{id}")
    int update(Magazine magazine);
}
