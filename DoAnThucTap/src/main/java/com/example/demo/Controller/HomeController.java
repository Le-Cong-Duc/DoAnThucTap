package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/signUp")
    public String signUp() {
        return "signUp";
    }

    @GetMapping("/signIn")
    public String signIn() {
        return "signIn";
    }

    @GetMapping("/duAn")
    public String duAn() {
        return "Admin/QuanLyDuAn";
    }

    @GetMapping("/nhanSu")
    public String nhanSu() {
        return "Admin/QuanLyNhanSu";
    }
}
