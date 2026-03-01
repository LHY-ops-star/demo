package com.cg.controller;

import com.cg.pojo.Categories;
import com.cg.pojo.Result;
import com.cg.service.CategoriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoriesService categoriesService;

    // 管理员修改文章分类
    @PutMapping("/update")
    public Result update(@RequestBody Categories categories){
        return categoriesService.update(categories);
    }

    // 管理员添加文章分类
    @PostMapping("/add")
    public Result add(@RequestBody Categories categories){
        return categoriesService.add(categories);
    }

    // 管理员删除文章分类
    @DeleteMapping("/delete" + "/{id}")
    public Result delete(@PathVariable Integer id){
        return categoriesService.delete(id);
    }

    // 管理员审核文章
    @GetMapping("/audit" + "/{id}" + "/{status}")
    public Result audit(@PathVariable Long id, @PathVariable Integer status){
        return categoriesService.audit(id, status);
    }

    // 管理员获取文章点击量
    @GetMapping("/getClick")
    public Result getClick(){
        return categoriesService.getClick();
    }
}
