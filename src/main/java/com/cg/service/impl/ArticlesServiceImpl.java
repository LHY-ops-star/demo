package com.cg.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cg.pojo.Articles;
import com.cg.pojo.Categories;
import com.cg.pojo.Comments;
import com.cg.pojo.Result;
import com.cg.service.ArticlesService;
import com.cg.mapper.ArticlesMapper;
import com.cg.service.CategoriesService;
import com.cg.service.CommentsService;
import com.cg.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
* @author lhy30
* @description 针对表【articles】的数据库操作Service实现
* @createDate 2025-12-15 22:28:39
*/
@Service
public class ArticlesServiceImpl extends ServiceImpl<ArticlesMapper, Articles>
    implements ArticlesService{

    @Autowired
    private CategoriesService categoriesService;

    @Autowired
    private CommentsService commentsService;

    @Autowired
    private ArticlesMapper articlesMapper;

    // 根据文章分类获取文章列表
    @Override
    public Result getListByCategory(Integer categoryId){

        List<Articles> list = articlesMapper.getListByCategory(categoryId);
        return Result.success(list);
    }


    // 获取已审核的文章列表
    @Override
    public Result getAuditedList(){
        List<Articles> list = articlesMapper.getList();
        return Result.success(list);
    }


    // 获取文章列表
    @Override
    public Result getList(){
        List<Articles> list = this.list();
        return Result.success(list);

    }
    // 根据文章id获取文章信息
    @Override
    public Result getById(Long id){
        return Result.success(articlesMapper.getById( id));
    }

    // 根据当前用户获取文章列表
    @Override
    public Result getListByUserId(){
        // 从ThreadLocal获取用户信息map
        Map<String, Object> claims = ThreadLocalUtil.get();
        // 从map中提取userId
        Long userId = ((Number) claims.get("id")).longValue();
//        System.out.println(userId);
        LambdaQueryWrapper<Articles> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Articles::getAuthorId, userId);
        List<Articles> list = this.list(queryWrapper);
        if (list == null){
            return Result.error("没有文章");
        }
        return Result.success(list);
    }

    // 用户删除自己文章
    @Override
    public Result delete(Long id){
        // 获取当前用户id
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();

        LambdaQueryWrapper<Articles> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Articles::getId, id);
        Articles articles = this.getOne(queryWrapper);

        if (articles == null) {
            return Result.error("文章不存在");
        }
        // 增加权限判断：只有作者本人可以删除
        if (!articles.getAuthorId().equals(userId)) {
            return Result.error("无权限删除该文章");
        }
        this.removeById(id);
        return Result.success("删除成功");
    }

    // 用户更新自己文章
    @Override
    public Result update(Articles articles){
        // 获取当前用户id
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();

        // 检查文章是否存在且属于当前用户
        LambdaQueryWrapper<Articles> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Articles::getId, articles.getId());
        Articles existingArticle = this.getOne(queryWrapper);

        if (existingArticle == null) {
            return Result.error("文章不存在");
        }

        if (!existingArticle.getAuthorId().equals(userId)) {
            return Result.error("无权限更新该文章");
        }

        // 设置更新时间为当前时间
        articles.setUpdatedAt(new Date(System.currentTimeMillis()));

        // 执行更新操作
        this.updateById(articles);
        return Result.success("更新成功");
    }

    // 用户发布文章
    @Override
    public Result add(Articles articles){
        // 获取当前用户id
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();
        articles.setAuthorId(userId);
        articles.setCreatedAt(new Date(System.currentTimeMillis()));
        articles.setUpdatedAt(new Date(System.currentTimeMillis()));
        this.save(articles);
        return Result.success("发布成功");
    }

    // 获取文章分类
    @Override
    public Result getCategory(){
        LambdaQueryWrapper<Categories> queryWrapper = new LambdaQueryWrapper<>();
        List<Categories> list = categoriesService.list(queryWrapper);
        if (list == null){
            return Result.error("没有分类");
        }
        return Result.success(list);
    }

    // 用户查询自己的评论
    @Override
    public Result getMyComments(){
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();

        LambdaQueryWrapper<Comments> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Comments::getUserId, userId);
        List<Comments> comments = commentsService.list(queryWrapper);
        if (comments == null){
            return Result.error("没有评论");
        }
        return Result.success(comments);
    }
    // 添加点击量
    @Override
    public Result click(Long id){
        // 只查询需要的字段，避免查询不存在的 name 字段
        LambdaQueryWrapper<Articles> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(Articles::getId, Articles::getViewCount) // 明确指定查询字段
                .eq(Articles::getId, id);
        Articles articles = this.getOne(queryWrapper);

        if (articles != null) {
            articles.setViewCount(articles.getViewCount() + 1);
            this.updateById(articles);
            return Result.success("点击成功");
        }
        return Result.error("文章不存在");
    }


    // 添加评论
    @Override
    public Result addComment(Comments comments){
        // 获取当前用户id
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();
        System.out.println(userId);
        comments.setUserId(userId);
        comments.setCreatedAt(new Date(System.currentTimeMillis()));
        commentsService.save(comments);
        return Result.success("评论成功");
    }

    // 查看文章下的评论
    @Override
    public Result getComments(Long id){
        List<Comments> comments = articlesMapper.getComments(id);
        if (comments == null){
            return Result.error("没有评论");
        }
        return Result.success(comments);
    }

    // 获取当前用户的所有文章
    @Override
    public Result getAllArticle() {
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long id = ((Number) claims.get("id")).longValue();
        List<Articles> allArticle = articlesMapper.getAllArticle(id);
        return Result.success(allArticle);
    }

    // 根据用户的查询条件获取文章列表
    @Override
    public Result getByIdStatusArticle(Long id, Integer status) {
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();
        List<Articles> list = articlesMapper.getByIdStatusArticle(id, status, userId);
        return Result.success(list);
    }

    // 获取文章列表

    @Override
    public Result getArticles() {
        List<Articles> list = articlesMapper.getAllList();
        return Result.success(list);
    }

    // 根据条件查询文章列表
    @Override
    public Result getByIfList(String title, String username) {
        List<Articles> list = articlesMapper.getByIfList(title, username);
        return Result.success(list);
    }
}




