package com.itxianyao.controller;

import com.itxianyao.pojo.Emp;
import com.itxianyao.pojo.EmpQueryParam;
import com.itxianyao.pojo.PageResult;
import com.itxianyao.pojo.Result;
import com.itxianyao.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

/**员工管理
 * @author: xianyao_t
 * @date: 2022/5/16 16:05
 */
@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    EmpService empService;
//    @GetMapping()
//    public Result page(@RequestParam(defaultValue = "1") Integer page,
//                       @RequestParam (defaultValue = "10") Integer pageSize,
//                       String name, Integer gender,
//                       @DateTimeFormat (pattern = "yyyy-MM-dd") LocalDate begin,
//                       @DateTimeFormat (pattern = "yyyy-MM-dd") LocalDate end){
//        log.info("分页查询员工数据:{},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
//        PageResult <Emp> pageResult = empService.page(page,pageSize,name,gender,begin,end);
//        return Result.success(pageResult);
//    }

    @GetMapping()
    public Result page(EmpQueryParam empQueryParam ){
        log.info("分页查询员工数据:{}",empQueryParam);
        PageResult <Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping()
    public Result save(@RequestBody Emp emp){
        log.info("保存员工数据:{}",emp);
        empService.save(emp);
        return Result.success();
    }



    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("批量删除员工数据:{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("查询员工数据:{}",id);
        Emp emp = empService.findById(id);
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("更新员工数据:{}",emp);
        empService.update(emp);
        return Result.success();
    }
}
