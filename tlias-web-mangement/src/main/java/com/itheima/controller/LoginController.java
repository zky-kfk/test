package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
public class LoginController {
    @Autowired
    private EmpService empService;
    @PostMapping("/login")
    public Result login(@RequestBody Emp  emp){
        log.info("员工登录 {}" , emp);
        Emp loginEmp = empService.login(emp);
        if (loginEmp!= null){
            Map<String, Object> loginJwp = new HashMap<>();
            loginJwp.put("id", loginEmp.getId());
            loginJwp.put("username", loginEmp.getUsername());
            loginJwp.put("name", loginEmp.getName());
            String JWT = JwtUtils.generateJwt(loginJwp);
            return Result.success(JWT);
        }
        return Result.error("用户名或密码错误");
    }
}
