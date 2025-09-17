package com.itxianyao.controller;

import com.itxianyao.pojo.JobOption;
import com.itxianyao.pojo.Result;
import com.itxianyao.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/report")
public class ReportController {
    @Autowired
    private ReportService reportService;
    /**
     * 报表数据
     * @return
     */
    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        log.info("报表数据");
        JobOption jobOption =reportService.getEmpJobData();
        return Result.success(jobOption);

    }
    /**
     * 性别报表数据
     * @return
     */
    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("性别报表数据");

        List<Map<String,Object>> genderList=reportService.getEmpGenderData();
        return Result.success(genderList);
    }
}
