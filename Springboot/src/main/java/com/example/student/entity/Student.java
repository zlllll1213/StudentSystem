package com.example.student.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;

@TableName("student") // 对应数据库表 student
public class Student {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String studentNumber; // 学号
    private String name;          // 姓名
    private String gender;        // 性别
    private String college;
    private String major;
    private String phone;
    private String address;
    private Integer age;          // 年龄
    private LocalDateTime createTime; // 创建时间
    private String className;
    private String avatar;
    private String email;

    public String getAvatar() {return avatar;}
    public void setAvatar(String avatar) {this.avatar = avatar;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getClassName() {return className;}
    public void setClassName(String className) {this.className = className;}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public String getCollege() {return college;}

    public void setCollege(String college) {this.college = college;}

    public String getMajor() {return major;}

    public void setMajor(String major) {this.major = major;}

    public String getPhone() {return phone;}

    public void setPhone(String phone) {this.phone = phone;}

    public String getAddress() {return address;}

    public void setAddress(String address) {this.address = address;}
}