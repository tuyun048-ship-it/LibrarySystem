package com.library.mapper;

import com.library.entity.Reader;
import org.apache.ibatis.annotations.Param;

import java.util.List;

//读者
public interface ReaderMapper {
    //查询所有
    List<Reader> selectAll();

    //ID查询
    Reader selectById(@Param("readId") Integer readId);

    //证查询
    Reader selectByReaderNo(@Param("readerNo") String readerNo);

    //模糊查询
    List<Reader> selectByName(@Param("readName") String readName);

    //增
    int insert(Reader reader);

    //改读者
    int update(Reader reader);

    //停用读者
    int disableById(@Param("readId") Integer readId);

    //启用读者
    int enableById(@Param("readId") Integer readId);

    //校验读者
    int checkReaderStatus(@Param("readId") Integer readId);
}
