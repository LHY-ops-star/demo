package com.cg.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName articles
 */
@TableName(value ="articles")
@Data
public class Articles {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 
     */
    private String title;

    /**
     * 
     */
    private String content;

    /**
     * 
     */
    private Integer categoryId;
    @TableField(exist = false)
    private String name;
    @TableField(exist = false)
    private String username;
    @TableField(exist = false)
    private Integer count;

    /**
     * 
     */
    private Long authorId;

    /**
     * 
     */
    private Integer status;

    /**
     * 
     */
    private Integer viewCount;

    /**
     * 
     */
    private Integer likeCount;

    /**
     * 
     */
    private Date createdAt;

    /**
     * 
     */
    private Date updatedAt;
}