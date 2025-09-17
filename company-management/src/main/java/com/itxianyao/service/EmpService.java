package com.itxianyao.service;

import com.itxianyao.pojo.Emp;
import com.itxianyao.pojo.EmpQueryParam;
import com.itxianyao.pojo.LoginInfo;
import com.itxianyao.pojo.PageResult;

import java.util.List;

public interface EmpService {



    //PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);

    PageResult<Emp> page(EmpQueryParam empQueryParam);



    void save(Emp emp);

    /**
     * 员工登录
     * @param emp
     * @return
     */
    LoginInfo login(Emp emp);


    /**
     * 员工查询
     * @param id
     * @return
     */
    Emp findById(Integer id);

    /**
     * 员工更新
     * @param emp
     */
    void update(Emp emp);

    /**
     * 员工删除
     * @param ids
     */

    void delete(List<Integer> ids);
}
