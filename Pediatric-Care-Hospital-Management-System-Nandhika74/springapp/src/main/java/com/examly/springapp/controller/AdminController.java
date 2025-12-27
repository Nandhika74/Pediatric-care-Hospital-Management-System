package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin") // ✅ REQUIRED
public class AdminController {

    @GetMapping("/{id}")
    public Object getAdmin(@PathVariable int id) {
        return null;
    }
}
