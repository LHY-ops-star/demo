package com.cg.mapper;

import com.cg.pojo.Articles;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cg.pojo.Comments;

import java.util.List;

/**
* @author lhy30
* @description 针对表【articles】的数据库操作Mapper
* @createDate 2025-12-15 22:28:39
* @Entity com.cg.pojo.Articles
*/
public interface ArticlesMapper extends BaseMapper<Articles> {

    // 查询文章列表信息
    List<Articles> getList();

    // 根据文章分类id获取文章列表信息
    List<Articles> getListByCategory(Integer categoryId);

    // 根据文章id 查询具体得文章信息
    Articles getById(Long id);

    // 获取评论
    List<Comments> getComments(Long id);

    // 获取当前用户下的所有文章
    List<Articles> getAllArticle(Long id);

    // 根据用户输入的条件查询文章
    List<Articles> getByIdStatusArticle(Long id, Integer status,Long userId);

    // 获取全部文章列表
    List<Articles> getAllList();

    // 根据条件查询文章列表
    List<Articles> getByIfList(String title, String username);
}




