package com.library.service;

import com.library.entity.Reader;

import java.util.List;

public interface ReaderService {
    List<Reader> getSelectAll();

    Reader getReaderById(Integer readId);

    Reader login(String readerNo, String phone);

    void  register(Reader reader);

    void updateReader(Reader reader);

    void disableReader(Integer readId);

    void enableReader(Integer readId);
}
