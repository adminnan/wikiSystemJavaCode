package com.java.wiki4.req;

import jakarta.validation.constraints.NotNull;

public class UserQueryReq extends PageReq {

//    @NotNull(message = "【登录名】不能为空")
    private String loginName;

    public String getLoginName() {
        return loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    @Override
    public String toString() {
        return "UserQueryReq{" +
                "loginName='" + loginName + '\'' +
                "} " + super.toString();
    }
}
