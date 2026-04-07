package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DeptMapper{
    /*查询*/
    @Select("select * from dept")
    List<Dept> list();
    /*删除*/
    @Delete("delete from dept where id=#{id}" )
    void delect(Integer id);
    /*添加*/
    @Delete("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

    /*id查询*/
    @Select("select * from dept where id=#{id}")
    List<Dept> get(Integer id);

    /*修改*/
    @Update("update dept set name=#{name}, update_time=#{updateTime} where id=#{id}")
    void update(Dept dept1);
}
