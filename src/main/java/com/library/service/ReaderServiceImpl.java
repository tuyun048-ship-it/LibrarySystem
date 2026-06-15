package com.library.service;

import com.library.entity.Reader;
import com.library.mapper.ReaderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@Transactional
@Slf4j
public class ReaderServiceImpl implements ReaderService {
    @Autowired
    public ReaderMapper readerMapper;

    @Override
    public List<Reader> getSelectAll() {
        return readerMapper.selectAll();
    }

    @Override
    public Reader getReaderById(Integer readId) {
        return readerMapper.selectById(readId);
    }

    @Override
    public Reader login(String readerNo, String phone) {
        Reader reader=readerMapper.selectByReaderNo(readerNo);
        if (reader!=null&&reader.getPhone().equals(phone)&&reader.getStatus()==1){
            return reader;
        }
        return null;
    }

    @Override
    public void register(Reader reader) {
        String readerNo="LIB"+System.currentTimeMillis();
        reader.setReaderNo(readerNo);
        reader.setStatus(1);
        readerMapper.insert(reader);
        log.info("注册成功：{}", readerNo);
    }

    @Override
    public void updateReader(Reader reader) {
        readerMapper.update(reader);
    }

    @Override
    public void disableReader(Integer readId) {
        readerMapper.disableById(readId);
        log.info("停用读者：{}", readId);
    }

    @Override
    public void enableReader(Integer readId) {
        readerMapper.enableById(readId);
        log.info("启用读者：{}", readId);
    }
}
