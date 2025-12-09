package com.example.student.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.student.common.Result;
import com.example.student.entity.SysDept;
import com.example.student.entity.SysDict;
import com.example.student.mapper.SysDeptMapper;
import com.example.student.mapper.SysDictMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * 元数据接口
 */
@RestController
@RequestMapping("/meta")
public class MetaController {

    @Autowired
    private SysDictMapper dictMapper;
    @Autowired
    private SysDeptMapper deptMapper;

    // 1. 获取数据字典 (根据类型，如 gender)
    @GetMapping("/dict/{typeCode}")
    public Result<List<SysDict>> getDict(@PathVariable String typeCode) {
        QueryWrapper<SysDict> query = new QueryWrapper<>();
        query.eq("type_code", typeCode).orderByAsc("sort");
        return Result.success(dictMapper.selectList(query));
    }

    // 2. 获取学院-专业-班级 树形结构
    @GetMapping("/tree")
    public Result<List<SysDept>> getTree() {
        // 先查出所有数据
        List<SysDept> all = deptMapper.selectList(null);

        // 使用 Java Stream 拼装成树形结构 (简单的递归逻辑)
        // 1. 先找到所有根节点 (学院, parentId=0)
        List<SysDept> roots = all.stream()
                .filter(node -> node.getParentId() == 0)
                .collect(Collectors.toList());

        // 2. 递归找子节点
        for (SysDept root : roots) {
            fillChildren(root, all);
        }

        return Result.success(roots);
    }

    // 递归填充子节点
    private void fillChildren(SysDept parent, List<SysDept> all) {
        List<SysDept> children = all.stream()
                .filter(node -> node.getParentId().equals(parent.getId()))
                .collect(Collectors.toList());

        if (!children.isEmpty()) {
            parent.setChildren(children);
            for (SysDept child : children) {
                fillChildren(child, all);
            }
        }
    }
}
