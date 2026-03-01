package com.cg.controller;

import com.cg.pojo.Articles;
import com.cg.pojo.Comments;
import com.cg.pojo.Result;
import com.cg.service.ArticlesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticlesService articlesService;
    // 管理员获取文章列表
    @GetMapping("/list")
    public Result getList(){
        return articlesService.getArticles();
    }
    // 管理员根据条件查询文章列表
    @GetMapping("/listByCondition")
    public Result getListByCondition(@RequestParam(required = false) String title,@RequestParam(required = false)
                                     String username
                                     ){
        System.out.println("title:"+title);
        System.out.println("username:"+username);
        return articlesService.getByIfList(title,username);
    }
    // 前台获取已审核的文章列表
    @GetMapping("/listByStatus")
    public Result getListByStatus(){
        return articlesService.getAuditedList();
    }
    // 获取当前用户(后台)的文章列表
    @GetMapping("/myList")
    public Result getMyList(){
        return articlesService.getAllArticle();
    }

    // 前台根据文章分类获取文章列表
    @GetMapping("/listByCategory" + "/{categoryId}")
    public Result getListByCategory(@PathVariable Integer categoryId){
        System.out.println("categoryId:"+categoryId);
        return articlesService.getListByCategory(categoryId);
    }

    // 前台根据文章id获取文章详情
    @GetMapping("/detail" + "/{id}")
    public Result getDetail(@PathVariable Long id){
        return articlesService.getById(id);
    }
    // 后台用户删除自己文章
    @DeleteMapping("/delete" + "/{id}")
    public Result delete(@PathVariable Long id){
        return articlesService.delete( id);
    }
    // 后台用户修改自己文章
    @PutMapping("/update")
    public Result update(@RequestBody Articles articles){
        return articlesService.update(articles);
    }
    // 后台用户添加文章
    @PostMapping("/add")
    public Result add(@RequestBody Articles articles){
        return articlesService.add(articles);
    }
    // 查询文章分类
    @GetMapping("/category")
    public Result getCategory(){
        return articlesService.getCategory();
    }
    // 用户查询自己的评论
    @GetMapping("/myComment")
    public Result getMyComment(){
        return articlesService.getMyComments();
    }
    // 用户添加评论
    @PostMapping("/addComment")
    public Result addComment(@RequestBody Comments  comments){
        return articlesService.addComment(comments);
    }
    // 前台查看文章下评论
    @GetMapping("/getComments" + "/{id}")
    public Result getComments(@PathVariable Long id){
        return articlesService.getComments(id);
    }
    // 添加点击量
    @GetMapping("/addClick" + "/{id}")
    public Result addClick(@PathVariable Long id){
        return articlesService.click(id);
    }

    // 根据用户的查询条件获取文章列表
    @GetMapping("/listByUserId")
    public Result getListByUserId(@RequestParam(required = false) Long id,
                                  @RequestParam(required = false) Integer status) {
        return articlesService.getByIdStatusArticle(id, status);
    }
}
