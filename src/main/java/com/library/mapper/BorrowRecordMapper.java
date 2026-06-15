package com.library.mapper;

import com.library.entity.BorrowRecord;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface BorrowRecordMapper {
    /**
     * 查询所有借阅记录
     */
    List<BorrowRecord> selectAll();

    /**
     * 根据ID查询借阅记录
     */
    BorrowRecord selectById(@Param("recordId") Integer recordId);

    /**
     * 查询某读者的所有借阅记录
     */
    List<BorrowRecord> selectByReaderId(@Param("readerId") Integer readerId);

    /**
     * 查询某图书的所有借阅记录
     */
    List<BorrowRecord> selectByBookId(@Param("bookId") Integer bookId);

    /**
     * 查询读者当前借阅中的记录（未还）
     */
    List<BorrowRecord> selectCurrentBorrow(@Param("readerId") Integer readerId);

    /**
     * 查询读者当前借阅数量
     */
    int countCurrentBorrow(@Param("readerId") Integer readerId);

    /**
     * 检查读者是否已借阅某本书（未还）
     */
    int countReaderBorrowBook(@Param("readerId") Integer readerId, @Param("bookId") Integer bookId);

    /**
     * 新增借阅记录
     */
    int insert(BorrowRecord record);

    /**
     * 还书（更新还书时间和状态）
     */
    int returnBook(@Param("recordId") Integer recordId,
                   @Param("returnTime") Date returnTime,
                   @Param("status") Integer status);

    /**
     * 续借（更新应还时间）
     */
    int renewBook(@Param("recordId") Integer recordId,
                  @Param("dueTime") Date dueTime);

    /**
     * 查询逾期未还的记录
     */
    List<BorrowRecord> selectOverdueRecords(@Param("currentDate") Date currentDate);

    /**
     * 统计读者借阅数量排行（热门读者）
     */
    List<Map<String, Object>> getActiveReaders();

    /**
     * 统计图书借阅次数排行（热门图书）
     */
    List<Map<String, Object>> getPopularBooks();

}
