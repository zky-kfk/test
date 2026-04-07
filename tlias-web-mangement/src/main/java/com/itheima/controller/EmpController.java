package com.itheima.controller;

import com.itheima.anno.MyLog;
import com.itheima.pojo.Emp;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;


    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,//@RequestParam用于获取请求参数
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Short gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end
                       ){
        PageBean pageBean = empService.page(page,pageSize,name,gender,begin,end);
        return Result.success(pageBean);
    }

    @MyLog//在删除员工时,记录日志
    @DeleteMapping("/{ids}")
    public Result delete( @PathVariable List< Integer> ids){
        log.info("批量删除员工: ids{}" , ids);
        empService.delete(ids);
        return Result.success();
    }

    @MyLog//在添加员工时,记录日志
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("新增员工 {}" , emp);
        empService.add(emp);
        return Result.success();
    }

    /*根据id查询数据*/
    @GetMapping("/{id}")
    public Result getByid(@PathVariable Integer id){
        log.info("根据id查询员工信息 {}" , id);
        Emp emp =  empService.getByid(id);
        return Result.success(emp);
    }

    @MyLog//在修改员工时,记录日志
    /*根据id修改数据*/
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息 {}" , emp);
        empService.update(emp);
        return Result.success();
    }

}
