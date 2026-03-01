package com.cg.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cg.mapper.ArticlesMapper;
import com.cg.pojo.Articles;
import com.cg.pojo.Categories;
import com.cg.pojo.Result;
import com.cg.service.ArticlesService;
import com.cg.service.CategoriesService;
import com.cg.mapper.CategoriesMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
* @author lhy30
* @description 针对表【categories】的数据库操作Service实现
* @createDate 2025-12-15 22:28:39
*/
@Service
public class CategoriesServiceImpl extends ServiceImpl<CategoriesMapper, Categories>
    implements CategoriesService{

    @Autowired
    private ArticlesMapper articlesMapper;

    // 修改文章分类
    @Override
    public Result update(Categories categories){
        this.updateById(categories);
        return Result.success("修改成功");
    }

    // 添加文章分类
    @Override
    public Result add(Categories categories){
        String name = categories.getName();
        if (name == null || name.equals("")){
            return Result.error("分类名称不能为空");
        }
        LambdaQueryWrapper<Categories> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Categories::getName, name);
        Categories one = this.getOne(queryWrapper);
        if (one != null){
            return Result.error("该分类已存在");
        }
        categories.setCreatedAt(new Date(System.currentTimeMillis()));
        this.save(categories);
        return Result.success("添加成功");
    }

    // 删除文章分类
    @Override
    public Result delete(Integer id){
        this.removeById(id);

        // 将当前文章分类下的文章分类id设置为默认值0
        LambdaUpdateWrapper<Articles> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Articles::getCategoryId, id)
                .set(Articles::getCategoryId, 0); // 设置为默认值

        articlesMapper.update(null, updateWrapper);
        return Result.success("删除成功");
    }




    // 审核文章
    @Override
    public Result audit(Long id, Integer status){
        LambdaQueryWrapper<Articles> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Articles::getId, id);
        Articles articles = articlesMapper.selectOne(queryWrapper);
        articles.setStatus(status);
        articlesMapper.updateById(articles);
        return Result.success("审核成功");
    }

    // 获取文章点击量
    @Override
    public Result getClick(){
        List<Articles> list = articlesMapper.selectList(null);
        return Result.success(list);
    }

}




