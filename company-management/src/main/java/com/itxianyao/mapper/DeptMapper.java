package com.itxianyao.mapper;

import com.itxianyao.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    /**
     * 查询所有部门信息
     * @return Dept列表
     */
    @Select("select id, name, create_time, update_time from dept order by update_time desc;")
    List<Dept> findAll();

    /**
     * 根据id删除部门信息
     * @param id
     */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    /**
     * 添加部门信息
     * @param dept
     */
    @Insert("insert into dept(name, create_time, update_time) values (#{name}, #{createTime}, #{updateTime})")
    void add(Dept dept);

    /**
     * 根据id查询部门信息
     * @param id
     * @return
     */
    @Select("select id, name, create_time, update_time from dept where id=#{id}")
    Dept findById(Integer id);


    /**
     * 根据id修改部门信息
     * @param dept
     */
    @Update("update dept set name =#{name},update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);
}
