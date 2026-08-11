package com.java.wiki4.service;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.java.wiki4.domain.Ebook;
import com.java.wiki4.domain.EbookExample;
import com.java.wiki4.mapper.EbookMapper;
import com.java.wiki4.req.EbookReq;
import com.java.wiki4.req.EbookSaveReq;
import com.java.wiki4.resp.EbookResp;
import com.java.wiki4.resp.PageResp;
import com.java.wiki4.util.CopyUtil;
import com.java.wiki4.util.SnowFlake;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class EbookService {
    @Resource
    private EbookMapper ebookMapper;

    /**
     * 查询所有数据
     * @param req
     * @return
     */
    public PageResp<EbookResp> list(EbookReq req){
        EbookExample ebookExample = new EbookExample();
        EbookExample.Criteria criteria = ebookExample.createCriteria();
        if(!ObjectUtils.isEmpty(req.getName())){
            criteria.andNameLike("%"+req.getName()+"%");
        }
//        Page<Ebook> page = PageHelper.startPage(req.getPageNum(), req.getPageSize());

        Page<EbookResp> page2=new Page<>(req.getPageNum(), req.getPageSize());
        IPage<EbookResp> ipage=ebookMapper.list(page2,ebookExample);

//        List<Ebook> ebooks = ebookMapper.selectByExample(ebookExample);
//        List<EbookResp> ebookRespList = new ArrayList<>();
//        for (Ebook ebook : ebooks) {
//            EbookResp ebookResp = new EbookResp();
//            BeanUtils.copyProperties(ebook,ebookResp);
//            对象复制
//            EbookResp ebookResp = CopyUtil.copy(ebook, EbookResp.class);
//            ebookRespList.add(ebookResp);
//        }
//        列表复制
//        List<EbookResp> ebookRespList = CopyUtil.copyList(ebooks, EbookResp.class);
//        PageResp<EbookResp> pageResp = new PageResp<>();
//        pageResp.setPageNum((page.getPageNum()));
//        pageResp.setList(ebookRespList);
//        pageResp.setTotal(ebookRespList.size());
        PageResp<EbookResp> pageResp = new PageResp<>();
            pageResp.setiPage(ipage);
        return pageResp;
    }

    /**
     * 根据名字搜索结果
     * @param req
     * @return
     */
    public PageResp<EbookResp> selectByName(EbookReq req){
//        Page<Ebook> page = PageHelper.startPage(req.getPageNum(), req.getPageSize());

        Page<EbookResp> page2=new Page<>(req.getPageNum(), req.getPageSize());
        IPage<EbookResp> ipage=ebookMapper.selectByName(page2,req.getName());

//        List<Ebook> ebooks = ebookMapper.selectByExample(ebookExample);
//        List<EbookResp> ebookRespList = new ArrayList<>();
//        for (Ebook ebook : ebooks) {
//            EbookResp ebookResp = new EbookResp();
//            BeanUtils.copyProperties(ebook,ebookResp);
//            对象复制
//            EbookResp ebookResp = CopyUtil.copy(ebook, EbookResp.class);
//            ebookRespList.add(ebookResp);
//        }
//        列表复制
//        List<EbookResp> ebookRespList = CopyUtil.copyList(ebooks, EbookResp.class);
//        PageResp<EbookResp> pageResp = new PageResp<>();
//        pageResp.setPageNum((page.getPageNum()));
//        pageResp.setList(ebookRespList);
//        pageResp.setTotal(ebookRespList.size());
        PageResp<EbookResp> pageResp = new PageResp<>();
        pageResp.setiPage(ipage);
        return pageResp;
    }
    /**
     * 保存
     */
    public void save(EbookSaveReq req){
        ebookMapper.save(req);
    }

    /**
     * 保存或者修改
     */
    public void updateEbook(EbookSaveReq req){
        ebookMapper.updateEbook(req);
    }

    /**
     * 删除
     */
    public void deleteEbook(EbookSaveReq req){
        ebookMapper.deleteEbook(req);
    }

}
