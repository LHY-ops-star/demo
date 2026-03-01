package com.cg.service;

import com.cg.pojo.Articles;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cg.pojo.Comments;
import com.cg.pojo.Result;

/**
* @author lhy30
* @description 针对表【articles】的数据库操作Service
* @createDate 2025-12-15 22:28:39
*/
public interface ArticlesService extends IService<Articles> {

    // 根据文章分类获取文章列表
    Result getListByCategory(Integer categoryId);

    // 获取已审核的文章列表
    Result getAuditedList();

    // 根据文章id获取文章信息
    Result getById(Long id);

    // 获取文章列表
    Result getList();

    // 获取当前用户的文章列表
    Result getListByUserId();

    // 用户删除自己文章
    Result delete(Long id);

    // 用户修改自己文章
    Result update(Articles articles);

    // 用户添加文章
    Result add(Articles articles);

    // 获取文章分类信息
    Result getCategory();

    // 用户查询自己的评论
    Result getMyComments();

    // 添加点击量
    Result click(Long id);

    // 添加评论
    Result addComment(Comments  comments);

    // 查看文章下的评论
    Result getComments(Long id);

    // 获取当前用户下的所有文章列表信息
    Result getAllArticle();

    // 根据用户的条件查询文章列表
    Result getByIdStatusArticle(Long id, Integer status);

    // 获取全部文章
    Result getArticles();

    // 根据条件查询文章
    Result getByIfList(String title, String username);
}
