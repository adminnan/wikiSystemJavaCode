package com.java.wiki4.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.java.wiki4.domain.Ebook;
import com.java.wiki4.domain.EbookExample;
import com.java.wiki4.req.EbookSaveReq;
import com.java.wiki4.resp.EbookResp;
import com.java.wiki4.resp.PageResp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface EbookMapper {

    IPage<EbookResp> list(Page<EbookResp> page2, EbookExample ebookExample);

    IPage<EbookResp> selectByName(Page<EbookResp> page2,
     @Param("ebookName")String name);
    void save(@Param("ebookSaveReq") EbookSaveReq ebookSaveReq);

    void updateEbook(@Param("ebookSaveReq") EbookSaveReq req);

    void deleteEbook(@Param("ebookSaveReq") EbookSaveReq req);
}
