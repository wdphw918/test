package com.itxianyao.controller;

import com.itxianyao.pojo.Dept;
import com.itxianyao.pojo.Result;
import com.itxianyao.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;
    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping
    public Result list() {
        System.out.println("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    /**
     * 删除部门数据
     * @param id
     * @return
     */
    @DeleteMapping
    public Result deleteById(Integer id) {
        //System.out.println("删除部门数据");
        log.info("删除部门数据:{}",id);
        deptService.deleteById(id);
        return Result.success();
    }

    /**
     * 新增部门数据
     * @param dept
     * @return
     */
    @PostMapping
    public Result add(@RequestBody Dept dept) {
        //System.out.println("新增部门数据"+dept);
        log.info("新增部门数据:{}",dept);
        deptService.add(dept);
        return Result.success();
    }

    /**
     * 根据id查询部门数据
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id) {
        //System.out.println("查询部门数据");
        log.info("根据id查询部门数据{}",id);
        Dept dept = deptService.findById(id);
        return Result.success(dept);
    }

    /**
     * 修改部门数据
     * @param dept
     * @return
     */
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        //System.out.println("修改部门数据");
        log.info("修改部门数据{}",dept);
        deptService.update(dept);
        return Result.success();
    }

}
