package com.itheima.service.impl;

import com.itheima.mapper.DeptMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private EmpMapper empMapper;
    @Override
    public List<Dept> list() {
        return deptMapper.list();
    }

//     @MyLog//在删除部门时,记录日志
    @Transactional(rollbackFor = Exception.class)//这样所有异常都可以回滚
   /* @Transactional(propagation = Propagation.REQUIRES_NEW)*/
    @Override
    public void delect(Integer id) {
        deptMapper.delect(id);
       /* int i = 10 / 0;//模拟异常,这里是运行时异常*/
        empMapper.delectByDeptId(id);
    }

//    @MyLog//在添加部门时,记录日志
    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.add(dept);
    }

    @Override
    public List<Dept> get(Integer id) {
        return deptMapper.get(id);
    }

//    @MyLog//在更新部门时,记录日志
    @Override
    public void update(Dept dept1) {
        dept1.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept1);
    }
}
