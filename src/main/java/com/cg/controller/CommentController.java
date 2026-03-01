package com.cg.controller;

import com.cg.pojo.Result;
import com.cg.service.CommentsService;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
public class CommentController {
    @Autowired
    private CommentsService commentsService;

    // 查询用户的评论列表
    @GetMapping("/list")
    public Result list() {
        return commentsService.getComment();
    }

    // 根据文章标题查询文章的评论
    @GetMapping("/getComments")
    public Result getComments(@RequestParam(required = false)
                                  String title){
        return commentsService.getByIdStatusArticle(title);
    }

    // 用户删除评论
    @DeleteMapping("/delete" + "/{id}")
    public Result delete(@PathVariable Long id){
        return commentsService.delete(id);
    }
}
