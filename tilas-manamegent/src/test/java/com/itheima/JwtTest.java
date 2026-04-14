package com.itheima;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    //生成JWT令牌
    @Test
    public void testGenerateJwt() {
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("id", 1);
        dataMap.put("username", "admin");
        String jwt =Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, "aXRoZWltYQ==")//指定加密算法和密钥
                .addClaims(dataMap)//添加自定义属性
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 ))//设置令牌生成时间
                .compact();
        System.out.println(jwt);
    }

    @Test
    public void testParseJwt() {
        String jwt = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc3NjAxNjc5OX0.6oXCze1-2eUi9fp6_RFcuMHHLiDn475H_1zRSa_zzUY";

        Claims claims = Jwts.parser()
                .setSigningKey("aXRoZWltYQ==")
                .parseClaimsJws(jwt)
                .getBody();
        System.out.println(claims);
    }
}
