package com.example.student.entity;

public class RegisterDTO {
    private String studentNumber;
    private String password;
    private String name;

    public String getStudentNumber() {return studentNumber;};
    public void setStudentNumber(String studentNumber) {this.studentNumber = studentNumber;}
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
}
