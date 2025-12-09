package com.example.student.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.util.List;
@TableName("sys_dept")

/**
 * 作为数据层实体类，映射数据库表 sys_dept
 */
public class SysDept {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private Long parentId;
    private Integer type;
    @TableField(exist = false)
    private List<SysDept> children;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Long getParentId() {
        return parentId;
    }
    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }
    public Integer getType() {
        return type;
    }
    public void setType(Integer type) {
        this.type = type;
    }
    public List<SysDept> getChildren() {
        return children;
    }
    public void setChildren(List<SysDept> children) {
        this.children = children;
    }
}
