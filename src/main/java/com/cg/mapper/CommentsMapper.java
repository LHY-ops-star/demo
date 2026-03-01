package com.cg.mapper;

import com.cg.pojo.Comments;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author lhy30
* @description 针对表【comments】的数据库操作Mapper
* @createDate 2025-12-15 22:28:39
* @Entity com.cg.pojo.Comments
*/
public interface CommentsMapper extends BaseMapper<Comments> {

    // 查询用户的评论列表
    List<Comments> getComment(Long id);

    // 根据条件查询评论列表
    List<Comments> getByIdStatusArticle(Long id,String title);
}




