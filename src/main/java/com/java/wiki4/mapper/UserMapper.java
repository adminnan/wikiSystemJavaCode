package com.java.wiki4.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.java.wiki4.domain.User;
import java.util.List;

import com.java.wiki4.domain.UserExample;
import com.java.wiki4.req.UserQueryReq;
import com.java.wiki4.resp.UserQueryResp;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    IPage<UserQueryResp> selectByExample(Page<UserQueryResp> page,@Param("userQueryReq") UserQueryReq req);

    List<User> selectByExample2(@Param("loginName") String loginName);
    List<User> selectByExample3(@Param("loginName") String loginName);

    int deleteByPrimaryKey(@Param("id") Integer id);

   void insert(@Param("user") User user);

   void updateByPrimaryKeySelective(@Param("user") User user);
    void updateByPrimaryKeySelective2(@Param("user") User user);
}
