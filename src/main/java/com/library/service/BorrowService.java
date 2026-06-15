package com.library.service;

import com.library.entity.BorrowRecord;
import java.util.List;

public interface BorrowService {

    void borrowBook(Integer readerId, Integer bookId);

    void returnBook(Integer recordId);

    void renewBook(Integer recordId);

    List<BorrowRecord> getReaderBorrowRecords(Integer readerId);

    List<BorrowRecord> getCurrentBorrow(Integer readerId);
}
