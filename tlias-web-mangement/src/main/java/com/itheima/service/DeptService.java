package com.itheima.service;

import com.itheima.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> list();

    void delect(Integer id);

    void add(Dept dept);

    List<Dept> get(Integer id);

    void update(Dept dept1);
}
