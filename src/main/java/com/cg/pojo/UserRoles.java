package com.cg.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * @TableName user_roles
 */
@TableName(value ="user_roles")
@Data
public class UserRoles {
    /**
     * 
     */
    @TableId
    private Long userId;
    private Integer roleId;
}