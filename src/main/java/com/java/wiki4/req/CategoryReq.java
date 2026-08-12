package com.java.wiki4.req;

import jakarta.validation.constraints.NotNull;

public class CategoryReq extends PageReq {

    @NotNull(message = "【名称】不能为空")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "CategoryReq{} " + super.toString();
    }
}
