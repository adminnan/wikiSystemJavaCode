package com.java.wiki4.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("ebook")
@Data
public class Ebook {

    @TableField("id")
    @TableId(value="id",type= IdType.AUTO)
    private Integer id;

    @TableField("name")
    private String name;

    @TableField("category1_id")
    private Integer category1Id;

    @TableField("category2_id")
    private Integer category2Id;

    @TableField("description")
    private String description;

    @TableField("cover")
    private String cover;

    @TableField("doc_count")
    private Integer docCount;

    @TableField("view_count")
    private Integer viewCount;

    @TableField("vote_count")
    private Integer voteCount;



    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", category1Id=").append(category1Id);
        sb.append(", category2Id=").append(category2Id);
        sb.append(", description=").append(description);
        sb.append(", cover=").append(cover);
        sb.append(", docCount=").append(docCount);
        sb.append(", viewCount=").append(viewCount);
        sb.append(", voteCount=").append(voteCount);
        sb.append("]");
        return sb.toString();
    }
}
