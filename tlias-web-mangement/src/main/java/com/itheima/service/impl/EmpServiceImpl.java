package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.PageBean;
import com.itheima.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    //分页查询员工
    @Override
    public PageBean page(Integer page, Integer pageSize, String name, Short gender, LocalDate begin, LocalDate end) {
       PageHelper.startPage(page,pageSize);
        List<Emp> list = empMapper.list(name,gender,begin,end);
        Page<Emp> page1 = (Page<Emp>) list;
        PageBean pageBean = new PageBean(page1.getTotal(),page1.getResult());
        return pageBean;
    }

    //批量删除员工
//    @MyLog//在批量删除员工时,记录日志
    @Override
    public void delete(List<Integer> ids) {
        empMapper.delete(ids);
    }

    //添加员工
//    @MyLog//在添加员工时,记录日志
    @Override
    public void add(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.add(emp);
    }

    //根据id查询员工
    @Override
    public Emp getByid(Integer id) {
        return empMapper.getByid(id);
    }

    //修改员工
//    @MyLog//在修改员工时,记录日志
    @Override
    public void update(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
    }

    //员工登录
  /*  @MyLog//在员工登录*/
    @Override
    public Emp login(Emp emp) {
        Emp e = empMapper.getNameAndPassword(emp);
        return e;
    }


  /*  @Override
    public PageBean page(Integer page, Integer pageSize) {
        long count = empMapper.count();
        //计算起始索引
        int start = (page - 1) * pageSize;
        List<Emp> page1 = empMapper.page(start, pageSize);
        PageBean pageBean = new PageBean(count , page1 );
        return pageBean;
    }*/
}
