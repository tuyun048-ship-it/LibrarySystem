package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/list")
    public String list (Model model, @RequestParam(value="keyword",required = false)String keyword){
        List<Book> books;
        if (keyword!=null&&!keyword.isEmpty()){
            books=bookService.searchBooks(keyword);
            model.addAttribute("keyword",keyword);
        }else {
            books=bookService.getAllBooks();
        }
        model.addAttribute("books",books);
        return "bookList";
    }

    @GetMapping("addPage")
    public String addPage(){
        return "bookForm";
    }

    @GetMapping("/editPage/{bookId}")
    public String editPage(@PathVariable Integer bookId, Model model) {
        Book book = bookService.getBookById(bookId);
        model.addAttribute("book", book);
        return "bookForm";
    }

    @PostMapping("/add")
    public String add(Book book) {
        bookService.addBook(book);
        return "redirect:/book/list";
    }

    @PostMapping("/update")
    public String update(Book book){
        bookService.updateBook(book);
        return "redirect:/book/list";
    }

    @GetMapping("/delete/{bookId}")
    public String delete(@PathVariable Integer bookId) {
        bookService.deleteBook(bookId);
        return "redirect:/book/list";
    }
}

