package com.itxianyao.service;

import com.itxianyao.pojo.Dept;

import java.util.List;

public interface DeptService {
    /**
     * 查询所有部门信息
     * @return
     */
    List<Dept> findAll();
    /**
     * 删除部门信息
     * @param id
     */
    void deleteById(Integer id);

    /**
     * 添加部门信息
     * @param dept
     */
    void add(Dept dept);

    /**
     * 根据id查询部门信息
     * @param id
     * @return
     */
    Dept findById(Integer id);

    /**
     * 修改部门信息
     * @param dept
     */
    void update(Dept dept);
}
