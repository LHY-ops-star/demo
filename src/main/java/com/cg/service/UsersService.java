package com.cg.service;

import com.cg.pojo.Result;
import com.cg.pojo.Users;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author lhy30
* @description 针对表【users】的数据库操作Service
* @createDate 2025-12-15 22:28:39
*/
public interface UsersService extends IService<Users> {

    Result<String> login(String username, String password);

    // 查询用户信息
    Result getInfo();
}
