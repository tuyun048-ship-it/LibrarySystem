package com.library.mapper;

import com.library.entity.Book;
import org.apache.ibatis.annotations.Param;
import java.util.List;


public interface BookMapper {
    //查询所有图书
    List<Book> selectAll();
    //ID查询
    Book selectById(@Param("bookId") Integer bookId);
    //模糊查询
    List<Book> searchBooks(@Param("keyword") String keyword);
    //分类查询图书
    List<Book> selectByCategory(@Param("category") String category);
    //增
    int insert(Book book);
    //改
    int update(Book book);
    //逻辑删除
    int deleteById(@Param("bookId") Integer bookId);

    //更新库存
    int updateStock(@Param("bookId") Integer bookId, @Param("change") Integer change);

    //查询库存
    Integer selectStock(@Param("bookId") Integer bookId);
}
