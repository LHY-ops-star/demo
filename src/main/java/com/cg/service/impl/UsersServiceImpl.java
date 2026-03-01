package com.cg.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cg.mapper.UserRolesMapper;
import com.cg.pojo.Result;
import com.cg.pojo.UserRoles;
import com.cg.pojo.Users;
import com.cg.service.UserRolesService;
import com.cg.service.UsersService;
import com.cg.mapper.UsersMapper;
import com.cg.utils.JwtUtil;
import com.cg.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
* @author lhy30
* @description 针对表【users】的数据库操作Service实现
* @createDate 2025-12-15 22:28:39
*/
@Service
public class UsersServiceImpl extends ServiceImpl<UsersMapper, Users>
    implements UsersService{

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRolesMapper userRolesMapper;
    @Override
    public Result<String> login(String username, String password){
        LambdaQueryWrapper<Users> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Users::getUsername, username);
        Users user = getOne(queryWrapper);
        if (user == null){
            return Result.error("用户不存在");
        }
        if (passwordEncoder.matches(password, user.getPassword())){
            // 密码正确
            // 生成Token
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", user.getId());
            claims.put("username", user.getUsername());
            String token = JwtUtil.genToken(claims);
            return Result.success("登录成功", token);
        }else {
            return Result.error("密码错误");
        }
    }

    // 获取当前用户
    @Override
    public Result getInfo(){
        Map<String, Object> claims = ThreadLocalUtil.get();
        Long userId = ((Number) claims.get("id")).longValue();
        String username = (String) claims.get("username");
        LambdaQueryWrapper<UserRoles> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserRoles::getUserId, userId);
        Integer roleId = userRolesMapper.selectOne(queryWrapper).getRoleId();
        Users user = new Users();
        user.setId(userId);
        user.setUsername(username);
        user.setRoleId(roleId);
        return Result.success(user);
    }
}




