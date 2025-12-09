package com.example.student.controller;

import com.example.student.common.Result;
import com.example.student.entity.LoginDTO;
import com.example.student.entity.User;
import com.example.student.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO loginDTO) {
        return userService.login(loginDTO);
    }

    @PostMapping("/register")
    public Result register(@RequestBody com.example.student.entity.RegisterDTO registerDTO) {
        return userService.register(registerDTO);
    }

    @PostMapping("/changePassword")
    public Result changePassword(@RequestBody com.example.student.entity.ChangePasswordDTO dto) {
        return userService.changePassword(dto);
    }
}