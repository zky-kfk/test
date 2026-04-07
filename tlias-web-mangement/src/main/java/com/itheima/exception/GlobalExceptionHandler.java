package com.itheima.exception;

import com.itheima.pojo.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoResourceFoundException.class)
    public Result handleNoResourceFoundException(NoResourceFoundException ex) {
        return Result.error("资源不存在：" + ex.getMessage());
    }
    @ExceptionHandler(Exception.class)
    public Result ex(Exception  ex){
        ex.printStackTrace();
        return Result.error("对不起,操作错误");
    }
}
