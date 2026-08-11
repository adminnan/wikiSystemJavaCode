package com.java.wiki4.resp;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("ebook")
@Data
public class CategoryResp {


    @TableField("id")
    private Integer id;

    @TableField("parent")
    private Integer parent;

    @TableField("name")
    private String name;


    @TableField("sort")
    private Integer sort;


    @Override
    public String toString() {
        return "CategoryResp{" +
                "id=" + id +
                ", parent=" + parent +
                ", name='" + name + '\'' +
                ", sort=" + sort +
                '}';
    }
}
