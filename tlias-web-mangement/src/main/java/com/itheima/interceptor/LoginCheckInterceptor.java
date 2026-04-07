package com.itheima.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.itheima.pojo.Result;
import com.itheima.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
@Slf4j
public class LoginCheckInterceptor implements HandlerInterceptor {
    @Override//在资源前置处理 true放行，false拦截
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        //获取请求路径
        String url = request.getRequestURI().toString();
        log.info("拦截请求2：{}",url);

        //登录相关请求，放行
        if (url.contains("login")){
            return true;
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
            return  false;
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
            return  false;
        }

        /*放行*/
        log.info("令牌验证成功");
         return true;
    }

    @Override //在资源处理之后进行调用，但是在视图被渲染之前（Controller方法调用之后）
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override //在视图被渲染之后进行调用，一般用于资源清理
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
