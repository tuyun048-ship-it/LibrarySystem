package com.library.controller;

import com.library.entity.BorrowRecord;
import com.library.entity.Reader;
import com.library.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/borrow")
public class BorrowController {
    @Autowired
    private BorrowService borrowService;

    @PostMapping("/add")
    public String borrow(@RequestParam Integer bookId, HttpSession session) {
        Reader reader = (Reader) session.getAttribute("reader");
        if (reader == null) {
            return "redirect:/index.jsp";
        }

        try {
            borrowService.borrowBook(reader.getReadId(), bookId);
        } catch (Exception e) {
            session.setAttribute("error", e.getMessage());
        }

        return "redirect:/book/list";
    }
    // 还书
    @GetMapping("/return/{recordId}")
    public String returnBook(@PathVariable Integer recordId, HttpSession session) {
        try {
            borrowService.returnBook(recordId);
        } catch (Exception e) {
            session.setAttribute("error", e.getMessage());
        }
        return "redirect:/borrow/myRecords";
    }

    // 续借
    @GetMapping("/renew/{recordId}")
    public String renew(@PathVariable Integer recordId, HttpSession session) {
        try {
            borrowService.renewBook(recordId);
        } catch (Exception e) {
            session.setAttribute("error", e.getMessage());
        }
        return "redirect:/borrow/myRecords";
    }

    // 我的借阅记录
    @GetMapping("/myRecords")
    public String myRecords(Model model, HttpSession session) {
        Reader reader = (Reader) session.getAttribute("reader");
        if (reader == null) {
            return "redirect:/index.jsp";
        }

        List<BorrowRecord> records = borrowService.getReaderBorrowRecords(reader.getReadId());
        model.addAttribute("records", records);
        return "records";
    }


}
