package com.library.libraryspringboot.mapper;

import com.library.libraryspringboot.entity.Dvd;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DvdMapper {

    @Insert("INSERT INTO dvd(id, title, minutes, status, borrow_date, due_date)" +
            "VALUES(#{id}, #{title}, #{minutes}, #{status}, #{borrowDate}, #{dueDate})")
    int insert(Dvd dvd);

    @Select("SELECT * FROM dvd ORDER BY id")
    List<Dvd> findAll();

    @Select("SELECT * FROM dvd WHERE id = #{id}")
    Dvd findById(String id);

    @Select("SELECT COALESCE(CONCAT('DV', LPAD(MAX(CAST(SUBSTRING(id, 3) AS UNSIGNED)) + 1, 4, '0')), 'DV0001') FROM dvd")
    String nextId();

    @Update("UPDATE dvd SET title=#{title}, minutes=#{minutes}, status=#{status}, " +
            "borrow_date=#{borrowDate}, due_date=#{dueDate} WHERE id=#{id}")
    int update(Dvd dvd);
}
