package com.cg.Filter;

import com.cg.pojo.Result;
import com.cg.utils.JwtUtil;
import com.cg.utils.ThreadLocalUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private ObjectMapper objectMapper;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // 获取请求头中的token 123
        String token = request.getHeader("Authorization");

        if (token != null && !token.isEmpty()) {
            try {
                // 验证token有效性
                Map<String, Object> claims = JwtUtil.parseToken(token);
                // 将用户信息存入SecurityContext
                Long userId = ((Number) claims.get("id")).longValue();
                String username = (String) claims.get("username");

                // 创建Authentication对象
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(username, null, Collections.emptyList());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authentication);

                // 同时存储到ThreadLocal供业务使用
                ThreadLocalUtil.set(claims);

            } catch (Exception e) {
                // 使用 debug 级别替代 error 级别，避免详细堆栈输出
                logger.debug("Token validation failed: {}");
                // 返回标准化的错误响应
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json;charset=UTF-8");
                Result<Void> result = Result.error("无效的token");
                response.getWriter().write(objectMapper.writeValueAsString(result));
                return;
            }
        }

        filterChain.doFilter(request, response);

        // 清理ThreadLocal
        ThreadLocalUtil.remove();
    }

}
