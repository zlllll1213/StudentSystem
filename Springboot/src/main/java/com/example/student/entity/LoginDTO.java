package com.example.student.entity; // 暂时放在 entity

public class LoginDTO {
    private String username;
    private String password;
    private String captcha; // 用户输入的验证码
    private String uuid;    // 验证码的 Key
    private Integer role;
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getCaptcha() { return captcha; }
    public void setCaptcha(String captcha) { this.captcha = captcha; }
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    public Integer getRole() { return role; }
    public void setRole(Integer role) { this.role = role; }
}