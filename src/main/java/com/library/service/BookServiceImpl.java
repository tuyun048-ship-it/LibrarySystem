package com.library.service;


import com.library.entity.Book;

import com.library.mapper.BookMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookServiceImpl implements BookService{

    @Autowired
    private BookMapper bookMapper;

    @Override
    public List<Book> getAllBooks(){
        return bookMapper.selectAll();
    }

    @Override
    public Book getBookById(Integer bookId){
        return bookMapper.selectById(bookId);
    }

    @Override
    public List<Book> searchBooks(String keyword) {
        return bookMapper.searchBooks(keyword);
    }

    @Override
    public void addBook(Book book) {
        book.setTotal(1);
        bookMapper.insert(book);
    }

    @Override
    public void updateBook(Book book) {
        bookMapper.update(book);
    }

    @Override
    public void deleteBook(Integer bookId) {
        bookMapper.deleteById(bookId);
    }
}
