package com.cg.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cg.pojo.UserRoles;
import com.cg.pojo.Users;
import com.cg.service.UserRolesService;
import com.cg.mapper.UserRolesMapper;
import com.cg.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author lhy30
* @description 针对表【user_roles】的数据库操作Service实现
* @createDate 2025-12-15 22:28:39
*/
@Service
public class UserRolesServiceImpl extends ServiceImpl<UserRolesMapper, UserRoles>
    implements UserRolesService{
    @Autowired
    private UsersService usersService;

    @Override
    public boolean addUserRoles(String username,String roleName){
        LambdaQueryWrapper<Users> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Users::getUsername, username);
        Users user = usersService.getOne(queryWrapper);
        Long userId = user.getId();
        System.out.println(roleName);
        Integer roleId = Integer.valueOf(roleName);
        UserRoles userRoles = new UserRoles();
        userRoles.setUserId(userId);
        userRoles.setRoleId(roleId);
        return save(userRoles);
    }
}




