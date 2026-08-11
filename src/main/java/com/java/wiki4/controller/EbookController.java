package com.java.wiki4.controller;

import com.java.wiki4.domain.Ebook;
import com.java.wiki4.req.EbookReq;
import com.java.wiki4.req.EbookSaveReq;
import com.java.wiki4.resp.CommonResp;
import com.java.wiki4.resp.EbookResp;
import com.java.wiki4.resp.PageResp;
import com.java.wiki4.service.EbookService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ebook")
public class EbookController {
    @Resource
    private EbookService ebookService;
//    @GetMapping("/list")
////    @ResponseBody
//    public CommonResp list(EbookReq req){
//        CommonResp<List<EbookResp>> resp = new CommonResp<>();
//        List<EbookResp> list=ebookService.list(req);
//        resp.setContent(list);
//        return resp;
//    }

    @GetMapping("/list")
//    @ResponseBody
    public CommonResp list(@Valid EbookReq req){
        CommonResp<PageResp<EbookResp>> resp = new CommonResp<>();
        PageResp<EbookResp> PageResp=ebookService.list(req);
        resp.setContent(PageResp);
        return resp;
    }

    @GetMapping("/selectByName")
//    @ResponseBody
    public CommonResp selectByName(@Valid EbookReq req){
        CommonResp<PageResp<EbookResp>> resp = new CommonResp<>();
        PageResp<EbookResp> PageResp=ebookService.selectByName(req);
        resp.setContent(PageResp);
        return resp;
    }

    @PostMapping("/save")
//    @ResponseBody
    public CommonResp save(@RequestBody EbookSaveReq req){
        CommonResp resp = new CommonResp<>();
        if(req.getId()!=0){
            ebookService.save(req);
        }else if(req.getId()==0){
            ebookService.updateEbook(req);
        }
        return resp;
    }
    @PostMapping("/deleteEbookById")
//    @ResponseBody
    public CommonResp deleteEbook(@RequestBody EbookSaveReq req){
        CommonResp resp = new CommonResp<>();
        if(req.getId()!=0){
            ebookService.deleteEbook(req);
        }
        return resp;
    }
    @GetMapping("/deleteById")
//    @ResponseBody
    public CommonResp deleteEbook2(EbookSaveReq req){
        CommonResp resp = new CommonResp<>();
        if(req.getId()!=0){
            ebookService.deleteEbook(req);
        }
        return resp;
    }
}
