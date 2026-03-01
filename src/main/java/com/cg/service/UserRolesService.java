package com.cg.service;

import com.cg.pojo.UserRoles;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author lhy30
* @description 针对表【user_roles】的数据库操作Service
* @createDate 2025-12-15 22:28:39
*/
public interface UserRolesService extends IService<UserRoles> {

    boolean addUserRoles(String username, String roleName);
}
