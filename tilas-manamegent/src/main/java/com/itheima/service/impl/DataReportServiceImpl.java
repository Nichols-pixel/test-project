package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.ClazzOption;
import com.itheima.pojo.JobOption;
import com.itheima.service.DataReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DataReportServiceImpl implements DataReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
        List<Map<String,Object> > list = empMapper.countEmpJobData();
        List<Object> jobList =  list.stream().map(map -> map.get("pos")).toList();
        List<Object> dataList =  list.stream().map(map -> map.get("num")).toList();
        return new JobOption(jobList,dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    @Override
    public List<Map<String, Object>> getstudentDegreeData() {
        return studentMapper.getstudentDegreeData();
    }

    @Override
    public ClazzOption getstudentCountData() {
        List<Map<String,Object> > list = studentMapper.getstudentCountData();
        List<Object> clazzList =  list.stream().map(map -> map.get("pos")).toList();
        List<Object> dataList =  list.stream().map(map -> map.get("num")).toList();
        return new ClazzOption(clazzList,dataList);
    }
}
