package com.itxianyao.mapper;

import com.itxianyao.pojo.Emp;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 员工信息
 */
@Mapper
public interface EmpMapper {
/**
 * 查询总记录数
 * @return
 */
//原始分页
//@Select("select count(*) from emp left join dept on emp.dept_id = dept.id")
//    public Long count();
//
//@Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time " +
//        "desc limit #{start},#{pageSize}")
//@Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc")

public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

/**
 * 新增员工
 * @param emp
 */
@Options(useGeneratedKeys = true,keyProperty = "id")//获取自增主键
@Insert("insert into emp(username,name,gender,phone,job,salary,image,entry_date,dept_id,create_time,update_time)" +
        "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

/**
 * 根据用户名和密码查询员工
 * @param emp
 * @return
 */
@Select("select * from emp where username=#{username} and password=#{password}")
    Emp selectByUsernameAndPassword(Emp emp);


/**
 * 根据id查询员工
 * @param id
 * @return
 */

    Emp findById(Integer id);

    /**
     * 更新员工信息
     * @param emp
     */
    void updateById(Emp emp);
/**
 * 批量删除员工
 * @param ids
 */

    void deleteByIds(List<Integer> ids);
    /**
     * 查询员工工作信息
     * @return
     */
    @MapKey("pos")
    List<Map<String,Object>>countEmpJobData();

    /**
     * 查询员工性别信息
     * @return
     */
    @MapKey("name")
    List<Map<String, Object>> getEmpGenderData();
}
