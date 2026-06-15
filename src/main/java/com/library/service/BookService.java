package com.library.service;

import com.library.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Integer bookId);

    List<Book> searchBooks(String keyword);

    void addBook(Book book);

    void updateBook(Book book);

    void deleteBook(Integer bookId);
}
