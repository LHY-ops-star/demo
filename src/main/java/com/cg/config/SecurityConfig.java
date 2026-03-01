package com.cg.config;

import com.cg.Filter.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity // 开启方法权限认证
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    @Bean
    SecurityFilterChain filterChain(HttpSecurity security) throws Exception{
        //配置用户认证(登录相关配置)
//        security.formLogin(configurer -> {
//            configurer
//                    //配置登录页面地址
//                    .loginPage("/user/login")
//                    //配置登录失败后默认重定向的页面
//                    .failureForwardUrl("/loginFail");
//        });



        // 配置权限认证
        security.authorizeHttpRequests(registry -> {
            registry
                    // 不需要认证的路径
                    .requestMatchers(
                                "/user/login",
                                "/user/register",
                                "/article/listByStatus",  // 放行前台获取已审核的文章列表
                                "/article/category",     // 放行获取文章分类信息
                               "/article/listByCategory/**", // 放行获取指定分类下的文章列表
                                "/article/detail/**" ,  // 放行根据id获取文章详情
                                "/article/getComments/**", // 放行获取当前用户的评论
                                 "/article/addClick/**"
                    ).permitAll()
                    // 需要认证的路径
                    .anyRequest().authenticated();
        });
        // 添加JWT认证过滤器
        security.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        //配置CSRF防御
        security.csrf(configurer -> {
            configurer.disable();
        });
        return security.build();
    }
}
