package com.cg.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cg.pojo.Result;
import com.cg.pojo.Users;
import com.cg.service.UserRolesService;
import com.cg.service.UsersService;
import com.cg.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class userController {
    @Autowired
    private UsersService usersService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRolesService userRolesService;
    // 注册
    @PostMapping("/register")
    public Result register(@RequestParam
                           String username,
                           @RequestParam
                           String  password,
                           String role) {
        // 根据用户名查询用户
        LambdaQueryWrapper<Users> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Users::getUsername, username);
        Users user = usersService.getOne(queryWrapper);
        if (user != null) {
            return Result.error("用户已存在");
        }
        user = new Users();
        user.setUsername(username);
        // 密码加密
        user.setPassword(passwordEncoder.encode(password));
        usersService.save(user);
        // 保存到用户表和角色表
        boolean result = userRolesService.addUserRoles(username, role);
        if (!result){
            return Result.error("注册失败");
        }

        return Result.success("注册成功");
    }

    // 登录
    @PostMapping("/login")
    public Result Login(@RequestParam
                            String username,
                        @RequestParam
                            String password){
        return usersService.login(username, password);
    }

    // 返回登录后的用户信息
    @GetMapping("/info")
    public Result info(){
        return usersService.getInfo();
    }
}
