package com.controllers;

import com.models.dto.UserDto;
import com.models.entity.User;
import com.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor

public class UserController {

    private final UserService userService;


    @GetMapping("/login_form")
    public String loginForm() {
        return "login";
    }

    @GetMapping("/login")
    public String login() {
            return "login";
    }

    @GetMapping("/register_form")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("user") UserDto userDto, HttpSession httpSession, Model model) {
        User user = userService.register(userDto);
        if (user != null) {
            model.addAttribute("message", "Đăng ký thành công");
            return "login";
        } else {
            model.addAttribute("message", "Đăng ký thất  bại");
            return "register";
        }
    }
        @GetMapping("/logout")
        public String logout(HttpSession httpSession){
            userService.logout(httpSession);
            return "login";
        }

        @GetMapping("/home")
    public String home() {
        return "home";
        }
    }

