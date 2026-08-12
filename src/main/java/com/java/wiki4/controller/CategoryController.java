package com.java.wiki4.controller;

import com.java.wiki4.req.CategoryReq;
import com.java.wiki4.req.CategorySaveReq;
import com.java.wiki4.resp.CommonResp;
import com.java.wiki4.resp.CategoryResp;
import com.java.wiki4.resp.PageResp;
import com.java.wiki4.service.CategoryService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Resource
    private CategoryService categoryService;
//    @GetMapping("/list")
////    @ResponseBody
//    public CommonResp list(CategoryReq req){
//        CommonResp<List<CategoryResp>> resp = new CommonResp<>();
//        List<CategoryResp> list=categoryService.list(req);
//        resp.setContent(list);
//        return resp;
//    }

    @GetMapping("/all")
//    @ResponseBody
    public CommonResp list(@Valid CategoryReq req){
        CommonResp<PageResp<CategoryResp>> resp = new CommonResp<>();
        PageResp<CategoryResp> PageResp=categoryService.list(req);
        resp.setContent(PageResp);
        return resp;
    }

    @GetMapping("/list")
//    @ResponseBody
    public CommonResp sortList(@Valid CategoryReq req){
        CommonResp<PageResp<CategoryResp>> resp = new CommonResp<>();
        PageResp<CategoryResp> PageResp=categoryService.orderBySort(req);
        resp.setContent(PageResp);
        return resp;
    }


    @GetMapping("/selectByName")
//    @ResponseBody
    public CommonResp selectByName(@Valid CategoryReq req){
        CommonResp<PageResp<CategoryResp>> resp = new CommonResp<>();
        PageResp<CategoryResp> PageResp=categoryService.selectByName(req);
        resp.setContent(PageResp);
        return resp;
    }

    @PostMapping("/save")
//    @ResponseBody
    public CommonResp save(@RequestBody CategorySaveReq req){
        CommonResp resp = new CommonResp<>();
        if(req.getId()!=0){
            categoryService.save(req);
        }else if(req.getId()==0){
            categoryService.save(req);
        }
        return resp;
    }
    @DeleteMapping("/delete/{id}")
//    @ResponseBody
    public CommonResp deleteCategory(@PathVariable int id){
        CommonResp resp = new CommonResp<>();
        if(id!=0){
            categoryService.delete(id);
        }
        return resp;
    }
    @GetMapping("/deleteById")
//    @ResponseBody
    public CommonResp deleteCategory2(CategorySaveReq req){
        CommonResp resp = new CommonResp<>();
        if(req.getId()!=0){
            categoryService.delete(req.getId());
        }
        return resp;
    }
}
