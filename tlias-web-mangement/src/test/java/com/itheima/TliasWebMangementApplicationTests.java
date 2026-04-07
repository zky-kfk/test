package com.itheima;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/*
@SpringBootTest
*/
class TliasWebMangementApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    public void getJwt(){
        Map<String, Object> claims= new HashMap<>();
        claims.put("id",1);
        claims.put("username","admin");
        String compact = Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, "itheima")
                .setClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + 36000 * 1000))
                .compact();
        System.out.println(compact);

    }

    @Test
    public void parseJwt(){
        Map<String, Object> claims = Jwts.parser()
                .setSigningKey("itheima")
                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwiZXhwIjoxNzc0OTkyNDMyLCJ1c2VybmFtZSI6ImFkbWluIn0.C28De9WIXSjFiyvXD9wH5wsH1rwo8P56InZxEunk300")
                .getBody();
        System.out.println(claims);
    }
}
