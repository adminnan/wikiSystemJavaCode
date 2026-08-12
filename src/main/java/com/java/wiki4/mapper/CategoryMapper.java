package com.java.wiki4.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.java.wiki4.domain.Category;
import com.java.wiki4.req.CategoryReq;
import com.java.wiki4.resp.CategoryResp;
import org.apache.ibatis.annotations.Param;

public interface CategoryMapper {
    IPage<CategoryResp> list(Page page,@Param("request") CategoryReq req);
    IPage<CategoryResp> orderBySort(Page page);

    IPage<CategoryResp> selectByName(Page page,@Param("category") CategoryReq category);
    int insert(@Param("category") Category category);

    void updateByPrimaryKey(@Param("category") Category category);

    int deleteByPrimaryKey(@Param("id") int id);
}
