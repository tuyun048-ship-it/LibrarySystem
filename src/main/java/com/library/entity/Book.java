package com.library.entity;

import lombok.Data;

@Data
public class Book {
    private Integer bookId;
    private String bookName;
    private String author;  // 作者
    private String status;  // 状态：1-可用 0-删除
    private Integer stock;  // 当前库存（可借数量）
    private String category;
    private Integer total;   // 总册数

    public Book(){

    }

    public Book(Integer bookId, String bookName, String author, String status, Integer stock, String category, Integer total) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.status = status;
        this.stock = stock;
        this.category = category;
        this.total = total;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookId=" + bookId +
                ", bookName='" + bookName + '\'' +
                ", author='" + author + '\'' +
                ", status='" + status + '\'' +
                ", stock=" + stock +
                ", category='" + category + '\'' +
                ", total=" + total +
                '}';
    }



    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }
}
