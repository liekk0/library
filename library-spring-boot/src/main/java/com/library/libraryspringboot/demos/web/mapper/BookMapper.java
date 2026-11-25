package com.library.libraryspringboot.demos.web.mapper;

import org.apache.ibatis.annotations.Mapper;

/**
 * 图书表的数据访问接口。
 * <p>
 * 接口没有实现类，MyBatis 会在启动时用动态代理生成实现，
 * SQL 通过注解（或 XML）提供。
 */
@Mapper
public interface BookMapper {
}
