package com.itheima.controller;


import com.itheima.pojo.ClazzOption;
import com.itheima.pojo.JobOption;
import com.itheima.pojo.Result;
import com.itheima.service.DataReportService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("/report")
public class DataReportControll {

    @Autowired
    private DataReportService dataReportService;


    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        log.info("查询员工数据统计结果");
        JobOption jobOption = dataReportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("查询员工性别数据统计结果");
        List<Map<String, Object>> genderList = dataReportService.getEmpGenderData();
        return Result.success(genderList);
    }

    @GetMapping("/studentDegreeData")
    public Result getstudentDegreeData(){
        log.info("查询学生学历信息数据统计结果");
        List<Map<String, Object>> degreeDataList = dataReportService.getstudentDegreeData();
        return Result.success(degreeDataList);
    }

    @GetMapping("/studentCountData")
    public Result getstudentCountData(){
        log.info("查询员工数据统计结果");
        ClazzOption clazzOption = dataReportService.getstudentCountData();
        return Result.success(clazzOption);
    }
}
