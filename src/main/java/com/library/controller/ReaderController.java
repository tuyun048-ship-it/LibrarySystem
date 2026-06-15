package com.library.controller;

import com.library.entity.Reader;
import com.library.service.ReaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/reader")
public class ReaderController {
    @Autowired
    private ReaderService readerService;

    // 登录
    @PostMapping("/login")
    public String login(@RequestParam String readerNo,
                        @RequestParam String phone,
                        HttpSession session) {
        Reader reader = readerService.login(readerNo, phone);
        if (reader != null) {
            session.setAttribute("reader", reader);
            return "redirect:/book/list";
        } else {
            session.setAttribute("error", "借阅证号或手机号错误");
            return "redirect:/index.jsp";
        }
    }

    // 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/index.jsp";
    }

    // 注册页面
    @GetMapping("/registerPage")
    public String registerPage() {
        return "register";
    }

    // 注册
    @PostMapping("/register")
    public String register(Reader reade, HttpSession session) {
        try {
            readerService.register(reade);
            session.setAttribute("success", "注册成功，请登录");
            return "redirect:/index.jsp";
        } catch (Exception e) {
            session.setAttribute("error", "注册失败：" + e.getMessage());
            return "redirect:/reader/registerPage";
        }
    }

    // 读者列表（管理员用）
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("readers", readerService.getSelectAll());
        return "readerList";
    }

    // 停用读者
    @GetMapping("/disable/{readId}")
    public String disable(@PathVariable Integer readId) {
        readerService.disableReader(readId);
        return "redirect:/reader/list";
    }

    // 启用读者
    @GetMapping("/enable/{readId}")
    public String enable(@PathVariable Integer readId) {
        readerService.enableReader(readId);
        return "redirect:/reader/list";
    }
}
