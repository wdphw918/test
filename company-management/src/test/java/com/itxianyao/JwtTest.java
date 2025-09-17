package com.itxianyao;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    public static void main(String[] args) {
        Map<String, Object>dataMap=new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");
        String jwt=Jwts.builder().signWith(SignatureAlgorithm.HS256, "aXR4aWFueWFv")
                .addClaims(dataMap)//添加自定义信息
                .setExpiration(new Date(System.currentTimeMillis()+3600*1000))//设置过期时间
                .compact();//生成 token
        System.out.println(jwt);
    }
    /**
     * 解析jwt令牌
     */

    @Test
    public void parseJwt(){
        String token="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc1NzU5MjY1N30.ESOZtnrQ7LJdeF5N6yO4oUVxidKhZOO23p2T9FlsgPk";
        Claims claims =Jwts.parser().setSigningKey("aXR4aWFueWFv")
                .parseClaimsJws( token)
                .getBody();
        System.out.println(claims);
    }
    }

