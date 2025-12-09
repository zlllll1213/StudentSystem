package com.example.student.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.student.common.Result;
import com.example.student.entity.Student;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 查：获取所有学生
    @GetMapping("/list")
    public Result<List<Student>> list() {
        List<Student> list = studentService.list();
        return Result.success(list);
    }
    @GetMapping("/info/{studentNumber}")
    public Result<Student> getInfoByNumber(@PathVariable String studentNumber) {
        QueryWrapper<Student> wrapper = new QueryWrapper<>();
        wrapper.eq("student_number", studentNumber);
        Student student = studentService.getOne(wrapper);
        return student == null ? Result.error("未找到档案") : Result.success(student);
    }

    // 增：添加学生
    @PostMapping("/add")
    public Result<?> add(@RequestBody Student student) {
        boolean save = studentService.save(student);
        return save ? Result.success() : Result.error("添加失败");
    }

    // 改：修改学生
    @PutMapping("/update")
    public Result<?> update(@RequestBody Student student) {
        boolean update = studentService.updateById(student);
        return update ? Result.success() : Result.error("修改失败");
    }

    // 删：删除学生
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        boolean remove = studentService.removeById(id);
        return remove ? Result.success() : Result.error("删除失败");
    }
}