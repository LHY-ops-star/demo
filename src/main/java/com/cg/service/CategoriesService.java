package com.cg.service;

import com.cg.pojo.Categories;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cg.pojo.Result;

/**
* @author lhy30
* @description 针对表【categories】的数据库操作Service
* @createDate 2025-12-15 22:28:39
*/
public interface CategoriesService extends IService<Categories> {

    // 修改文章分类
    Result update(Categories categories);

    // 添加文章分类
    Result add(Categories categories);

    // 删除文章分类
    Result delete(Integer id);

    // 审核文章
    Result audit(Long id, Integer status);

    // 获取文章点击量
    Result getClick();
}
