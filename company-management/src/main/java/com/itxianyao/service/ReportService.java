package com.itxianyao.service;

import com.itxianyao.pojo.JobOption;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


public interface ReportService {
    /**
     * 获取员工职位数据
     * @return
     */
    JobOption getEmpJobData();

    /**
     * 获取员工性别数据
     * @return
     */
    List<Map<String,Object>> getEmpGenderData();
}
