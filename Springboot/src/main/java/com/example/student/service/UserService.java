package com.example.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.entity.ChangePasswordDTO;
import com.example.student.entity.LoginDTO;
import com.example.student.entity.RegisterDTO;
import com.example.student.entity.User;
import com.example.student.common.Result;

public interface UserService extends IService<User> {
    // 定义登录业务方法

    Result login(LoginDTO loginDTO);
    Result register(RegisterDTO registerDTO);
    Result changePassword(ChangePasswordDTO changePasswordDTO);
}

