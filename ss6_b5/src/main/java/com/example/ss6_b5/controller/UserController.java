package com.example.ss6_b5.controller;

import com.example.ss6_b5.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public ModelAndView showUserList() {
        ModelAndView mav = new ModelAndView("userList");
        mav.addObject("users", userService.getAllUsers());
        return mav;
    }
}

