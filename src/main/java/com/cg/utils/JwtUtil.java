package com.cg.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;

import java.util.Date;
import java.util.Map;

public class JwtUtil {

    private static final String KEY = "cg";

    // 接受密钥和用户名，返回token
    public static String genToken(Map<String, Object> claims){
        return JWT.create()
                .withClaim("claims", claims)
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 12))
                .sign(Algorithm.HMAC256(KEY));
    }

    // 验证token,返回业务数据
    public static Map<String, Object> parseToken(String token) {
        try {
            return JWT.require(Algorithm.HMAC256(KEY))
                    .build()
                    .verify(token)
                    .getClaim("claims")
                    .asMap();
        } catch (com.auth0.jwt.exceptions.JWTDecodeException e) {
            throw new RuntimeException("无效的JWT token格式");
        } catch (com.auth0.jwt.exceptions.SignatureVerificationException e) {
            throw new RuntimeException("JWT签名验证失败");
        } catch (com.auth0.jwt.exceptions.TokenExpiredException e) {
            throw new RuntimeException("JWT token已过期");
        } catch (Exception e) {
            throw new RuntimeException("JWT验证异常");
        }
    }
}
