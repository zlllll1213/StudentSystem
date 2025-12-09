package com.example.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.common.Result;
import com.example.student.entity.*;
import com.example.student.mapper.UserMapper;
import com.example.student.service.StudentService;
import com.example.student.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private StudentService studentService;

    @Override
    public Result login(LoginDTO loginDTO) {

        String redisKey = "captcha:"+loginDTO.getUuid();
        String realCode=redisTemplate.opsForValue().get(redisKey);

        if(realCode==null){
            return Result.error("验证码已经过期，请刷新");
        }

        if(!realCode.equalsIgnoreCase(loginDTO.getCaptcha())){
            return Result.error("验证码错误");
        }

        redisTemplate.delete(redisKey);
        // 1. 根据用户名查询数据库
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, loginDTO.getUsername());
        User dbUser = this.getOne(wrapper);

        // 2. 校验用户是否存在
        if (dbUser == null) {
            return Result.error("用户不存在");
        }

        // 3. 校验密码 (简单版：明文比对；中等版：此处加入 MD5 或 BCrypt 加密比对)
        if (!dbUser.getPassword().equals(loginDTO.getPassword())) {
            return Result.error("密码错误");
        }

        if(loginDTO.getRole().intValue()!=dbUser.getRole().intValue()){
            return Result.error("身份选择错误，请确认你的角色");
        }

        // 4. 登录成功
        dbUser.setPassword(null); // 返回信息时不带密码，安全一点
        return Result.success(dbUser);
    }

    @Override
    public Result register(RegisterDTO registerDTO){
        //检查账号是否存在
        LambdaQueryWrapper<User> userWrapper = new LambdaQueryWrapper<>();
        userWrapper.eq(User::getUsername,registerDTO.getStudentNumber());
        if(this.count(userWrapper)>0)
            return Result.error("账号已存在");

        //检查档案是否存在
        LambdaQueryWrapper<Student> stuWrapper = new LambdaQueryWrapper<>();
        stuWrapper.eq(Student::getStudentNumber,registerDTO.getStudentNumber());
        Student student = studentService.getOne(stuWrapper);
        if(student==null)
            return Result.error("学好不存在，请联系管理员");

        //校验姓名
        if(!student.getName().equals(registerDTO.getName()))
            return Result.error("姓名与学号不匹配");

        //创建账号
        User newUser = new User();
        newUser.setUsername(registerDTO.getStudentNumber());
        newUser.setPassword(registerDTO.getPassword());
        newUser.setRole(1);
        this.save(newUser);
        return Result.success("注册成功");
    }
    @Override
    public Result changePassword(com.example.student.entity.ChangePasswordDTO dto) {
        // 1. 查询用户
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        User user = this.getOne(wrapper);

        if (user == null) {
            return Result.error("用户不存在");
        }

        // 2. 校验旧密码是否正确
        if (!user.getPassword().equals(dto.getOldPassword())) {
            return Result.error("旧密码错误，请重新输入");
        }

        // 3. 校验新密码是否和旧密码相同
        if (dto.getOldPassword().equals(dto.getNewPassword())) {
            return Result.error("新密码不能与旧密码相同");
        }

        // 4. 更新密码
        user.setPassword(dto.getNewPassword());
        boolean update = this.updateById(user);

        return update ? Result.success("密码修改成功，请重新登录") : Result.error("系统错误，修改失败");
    }
}