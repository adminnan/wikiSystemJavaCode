package com.java.wiki4.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.java.wiki4.domain.Category;
import com.java.wiki4.domain.CategoryExample;
import com.java.wiki4.mapper.CategoryMapper;
import com.java.wiki4.req.CategoryReq;
import com.java.wiki4.req.CategorySaveReq;
import com.java.wiki4.resp.CategoryResp;
import com.java.wiki4.resp.PageResp;
import com.java.wiki4.util.CopyUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
public class CategoryService {
    @Resource
    private CategoryMapper categoryMapper;

    /**
     * 查询所有数据
     * @param req
     * @return
     */
    public PageResp<CategoryResp> list(CategoryReq req){
//        Page<Category> page = PageHelper.startPage(req.getPageNum(), req.getPageSize());

        Page<CategoryResp> page2=new Page<>(req.getPageNum(), req.getPageSize());
        IPage<CategoryResp> ipage=categoryMapper.list(page2,req);

//        List<Category> categorys = categoryMapper.selectByExample(categoryExample);
//        List<CategoryResp> categoryRespList = new ArrayList<>();
//        for (Category category : categorys) {
//            CategoryResp categoryResp = new CategoryResp();
//            BeanUtils.copyProperties(category,categoryResp);
//            对象复制
//            CategoryResp categoryResp = CopyUtil.copy(category, CategoryResp.class);
//            categoryRespList.add(categoryResp);
//        }
//        列表复制
//        List<CategoryResp> categoryRespList = CopyUtil.copyList(categorys, CategoryResp.class);
//        PageResp<CategoryResp> pageResp = new PageResp<>();
//        pageResp.setPageNum((page.getPageNum()));
//        pageResp.setList(categoryRespList);
//        pageResp.setTotal(categoryRespList.size());
        PageResp<CategoryResp> pageResp = new PageResp<>();
            pageResp.setiPage(ipage);
        return pageResp;
    }

    /**
     * 根据sort排序
     * @param req
     * @return
     */
    public PageResp<CategoryResp> orderBySort(CategoryReq req){
//        Page<Category> page = PageHelper.startPage(req.getPageNum(), req.getPageSize());

        Page<CategoryResp> page2=new Page<>(req.getPageNum(), req.getPageSize());
        IPage<CategoryResp> ipage=categoryMapper.orderBySort(page2);

//        List<Category> categorys = categoryMapper.selectByExample(categoryExample);
//        List<CategoryResp> categoryRespList = new ArrayList<>();
//        for (Category category : categorys) {
//            CategoryResp categoryResp = new CategoryResp();
//            BeanUtils.copyProperties(category,categoryResp);
//            对象复制
//            CategoryResp categoryResp = CopyUtil.copy(category, CategoryResp.class);
//            categoryRespList.add(categoryResp);
//        }
//        列表复制
//        List<CategoryResp> categoryRespList = CopyUtil.copyList(categorys, CategoryResp.class);
//        PageResp<CategoryResp> pageResp = new PageResp<>();
//        pageResp.setPageNum((page.getPageNum()));
//        pageResp.setList(categoryRespList);
//        pageResp.setTotal(categoryRespList.size());
        PageResp<CategoryResp> pageResp = new PageResp<>();
        pageResp.setiPage(ipage);
        return pageResp;
    }

    /**
     * 根据name模糊排序
     * @param req
     * @return
     */
    public PageResp<CategoryResp> selectByName(CategoryReq req){
//        Page<Category> page = PageHelper.startPage(req.getPageNum(), req.getPageSize());

        Page<CategoryResp> page2=new Page<>(req.getPageNum(), req.getPageSize());
        IPage<CategoryResp> ipage=categoryMapper.selectByName(page2,req);
//        List<Category> categorys = categoryMapper.selectByExample(categoryExample);
//        List<CategoryResp> categoryRespList = new ArrayList<>();
//        for (Category category : categorys) {
//            CategoryResp categoryResp = new CategoryResp();
//            BeanUtils.copyProperties(category,categoryResp);
//            对象复制
//            CategoryResp categoryResp = CopyUtil.copy(category, CategoryResp.class);
//            categoryRespList.add(categoryResp);
//        }
//        列表复制
//        List<CategoryResp> categoryRespList = CopyUtil.copyList(categorys, CategoryResp.class);
//        PageResp<CategoryResp> pageResp = new PageResp<>();
//        pageResp.setPageNum((page.getPageNum()));
//        pageResp.setList(categoryRespList);
//        pageResp.setTotal(categoryRespList.size());
        PageResp<CategoryResp> pageResp = new PageResp<>();
        pageResp.setiPage(ipage);
        return pageResp;
    }
    /**
     * 保存
     */
    public void save(CategorySaveReq req) {
        Category category = CopyUtil.copy(req, Category.class);
        if (ObjectUtils.isEmpty(req.getId())||req.getId()==0) {
            // 新增
//            category.setId(snowFlake.nextId());
            categoryMapper.insert(category);
        } else {
            // 更新
            categoryMapper.updateByPrimaryKey(category);
        }
    }

//    删除分类
    public void delete(int id) {
        categoryMapper.deleteByPrimaryKey(id);
    }

}
