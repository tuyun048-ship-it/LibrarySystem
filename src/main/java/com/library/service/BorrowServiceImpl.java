package com.library.service;

import com.library.entity.Book;
import com.library.entity.BorrowRecord;
import com.library.entity.Reader;
import com.library.mapper.BookMapper;
import com.library.mapper.BorrowRecordMapper;
import com.library.mapper.ReaderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;

@Service
@Transactional
@Slf4j
public class BorrowServiceImpl implements BorrowService{

    @Autowired
    private BorrowRecordMapper borrowRecordMapper;

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private ReaderMapper readerMapper;
    //借书
    @Override
    public void borrowBook(Integer readerId, Integer bookId) {
        log.info("开始借书：readerId={}, bookId={}", readerId, bookId);

        Reader reader =readerMapper.selectById(readerId);
        if (reader==null||reader.getStatus()!=1){
            throw new RuntimeException("读者不存在或已停用");
        }

        Book book=bookMapper.selectById(bookId);
        if (book==null||book.getTotal()!=1){
            throw new RuntimeException("图书不存在");
        }
        if (book.getStock()<=0){
            throw new RuntimeException("图书库存不足");
        }

        int currentCount = borrowRecordMapper.countCurrentBorrow(readerId);
        if (currentCount >= 5) {
            throw new RuntimeException("已达到最大借阅数量（5本）");
        }

        int alreadyBorrow = borrowRecordMapper.countReaderBorrowBook(readerId, bookId);
        if (alreadyBorrow > 0) {
            throw new RuntimeException("您已借阅此书，不能重复借阅");
        }

        int updateStock = bookMapper.updateStock(bookId, -1);
        if (updateStock <= 0) {
            throw new RuntimeException("扣减库存失败");
        }

        BorrowRecord record=new BorrowRecord();
        record.setBookId(bookId);
        record.setReaderId(readerId);
        record.setBorrowTime(new Date());

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 30);
        record.setDueTime(cal.getTime());
        record.setStatus(0);

        borrowRecordMapper.insert(record);

        log.info("借书成功：readerId={}, bookId={}", readerId, bookId);


    }

    //还书
    @Override
    public void returnBook(Integer recordId) {
        log.info("开始还书：recordId={}", recordId);

        BorrowRecord record=borrowRecordMapper.selectById(recordId);
        if (record == null) {
            throw new RuntimeException("借阅记录不存在");
        }
        if (record.getStatus() != 0) {
            throw new RuntimeException("该书已归还");
        }

        Date returnTime=new Date();
        borrowRecordMapper.returnBook(recordId, returnTime, 1);

        bookMapper.updateStock(record.getBookId(),1);

        log.info("还书成功：recordId={}", recordId);
    }

    //续借
    @Override
    public void renewBook(Integer recordId) {
        log.info("开始续借：recordId={}", recordId);

        BorrowRecord record=borrowRecordMapper.selectById(recordId);
        if (record == null) {
            throw new RuntimeException("借阅记录不存在");
        }
        if (record.getStatus() != 0) {
            throw new RuntimeException("该书已归还，无法续借");
        }

        if (record.getDueTime().before(new Date())) {
            throw new RuntimeException("图书已超期，请先还书");
        }

        Calendar cal = Calendar.getInstance();
        cal.setTime(record.getDueTime());
        cal.add(Calendar.DAY_OF_MONTH, 15);

        borrowRecordMapper.renewBook(recordId, cal.getTime());

        log.info("续借成功：recordId={}", recordId);
    }

    //查询读者记录
    @Override
    public List<BorrowRecord> getReaderBorrowRecords(Integer readerId) {
        return borrowRecordMapper.selectByReaderId(readerId);
    }
    //查询读者未还
    @Override
    public List<BorrowRecord> getCurrentBorrow(Integer readerId) {
        return borrowRecordMapper.selectCurrentBorrow(readerId);
    }
}
