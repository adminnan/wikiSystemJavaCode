package com.java.wiki4.mapper;

import com.java.wiki4.domain.Test;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface TestMapper {

//        @Select("select `id`, `name`, `password` from `test`")
    public List<Test> list();
}
