package com.cg.service;

import com.cg.pojo.Comments;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cg.pojo.Result;

import java.util.List;

/**
* @author lhy30
* @description 针对表【comments】的数据库操作Service
* @createDate 2025-12-15 22:28:39
*/
public interface CommentsService extends IService<Comments> {

    // 查询用户的评论列表
    Result getComment();

    // 根据条件查询用户的评论列表
    Result getByIdStatusArticle(String title);

    // 用户删除自己评论
    Result delete(Long id);

}
