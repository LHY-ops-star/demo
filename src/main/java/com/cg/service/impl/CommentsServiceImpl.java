package com.cg.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cg.pojo.Comments;
import com.cg.pojo.Result;
import com.cg.service.CommentsService;
import com.cg.mapper.CommentsMapper;
import com.cg.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
* @author lhy30
* @description 针对表【comments】的数据库操作Service实现
* @createDate 2025-12-15 22:28:39
*/
@Service
public class CommentsServiceImpl extends ServiceImpl<CommentsMapper, Comments>
    implements CommentsService{

    @Autowired
    private CommentsMapper commentsMapper;

    // 查询用户的评论列表
    @Override
    public Result getComment() {
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();
        List<Comments> list = commentsMapper.getComment(userId);
        return Result.success(list);
    }

    // 根据文章标题查询文章的评论
    @Override
    public Result getByIdStatusArticle(String title) {
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();
        List<Comments> list =commentsMapper.getByIdStatusArticle(userId, title);
        return Result.success(list);
    }

    // 删除用户评论
    @Override
    public Result delete(Long id) {
        LambdaQueryWrapper<Comments> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Comments::getId, id);
        boolean remove = this.remove(queryWrapper);
        if (remove) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}




