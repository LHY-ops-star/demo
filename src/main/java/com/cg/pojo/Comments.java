package com.cg.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName comments
 */
@TableName(value ="comments")
@Data
public class Comments {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 
     */
    private Long articleId;
    @TableField(exist = false)
    private String title;

    /**
     * 
     */
    private Long userId;
    @TableField(exist = false)
    private String username;
    /**
     * 
     */
    private String content;

    /**
     * 
     */
    private Long parentId;

    /**
     * 
     */
    private Date createdAt;
}