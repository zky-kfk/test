package com.itheima.filter;

import com.alibaba.fastjson.JSONObject;
import com.itheima.pojo.Result;
import com.itheima.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.IOException;

@Slf4j
/*
@WebFilter(urlPatterns = "/*")
*/
public class DemoFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {


        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //获取请求路径
        String url = request.getRequestURI().toString();
        log.info("拦截请求：{}",url);

        //登录相关请求，放行
        if (url.contains("login")){
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        //获取请求头中的token
        String JWT = request.getHeader("token");
        //用的StringUtils类
        if (!StringUtils.hasLength(JWT)){
            log.info("请求头token为空");
            Result error = Result.error("NOT_LOGIN");
            //转换成JSON
            //用的阿里巴巴的fastjson
            String jsonString = JSONObject.toJSONString(error);
            response.getWriter().write(jsonString);
            return;
        }
        //解析token
        log.info("验证token...");
        try {
            JwtUtils.parseJWT(JWT);
        } catch (Exception e) {
            log.info("令牌验证失败");
            Result error = Result.error("NOT_LOGIN");
            //转换成JSON
            String jsonString = JSONObject.toJSONString(error);
            response.getWriter().write(jsonString);
            return;
        }

        /*放行*/
        log.info("令牌验证成功");
        filterChain.doFilter(servletRequest, servletResponse);
    }
}
