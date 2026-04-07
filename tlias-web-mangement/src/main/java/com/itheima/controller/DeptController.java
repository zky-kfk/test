package com.itheima.controller;

import com.itheima.anno.MyLog;
import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController  {
    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list(){
        log.info("全部数据");
        List<Dept> list = deptService.list();
        return Result.success(list);
    }

    @MyLog//在删除部门时,记录日志
    @DeleteMapping("/{id}")
    public Result delect(@PathVariable Integer id){
        log.info("删除部门: {}" , id);
        deptService.delect(id);

        return Result.success();
    }

    @MyLog//在添加部门时,记录日志
    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("添加部门: {}" , dept);
        deptService.add(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result get (@PathVariable Integer id){
        log.info("查询部门: {}" , id);
        List<Dept> depts = deptService.get(id);
        return Result.success(depts);
    }

    @MyLog//在更新部门时,记录日志
    @PutMapping
    public Result update(@RequestBody Dept dept1){
        log.info("修改部门: {}" , dept1);
        deptService.update(dept1);
        return Result.success();
    }
}
