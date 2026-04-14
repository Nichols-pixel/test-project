package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Clazzs;
import com.itheima.pojo.ClazzsQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper ClazzMapper;

    @Override
    public PageResult<Clazzs> pagelist(ClazzsQueryParam claQueryParam) {
        //设置分页参数
        PageHelper.startPage(claQueryParam.getPage(),claQueryParam.getPageSize());
        //执行查询
        List<Clazzs> clazzsList = ClazzMapper.list(claQueryParam);
        //解析查询结果，并封装
        Page<Clazzs> p = (Page<Clazzs>) clazzsList;
        return new PageResult<Clazzs>(p.getTotal(),p.getResult());
    }

    @Override
    public void insertClazz(Clazzs clazzs) {
        clazzs.setCreateTime(LocalDateTime.now());
        clazzs.setUpdateTime(LocalDateTime.now());
        ClazzMapper.insertClazz(clazzs);
    }

    @Override
    public void deleteClazzById(Integer id) {
        ClazzMapper.deleteClazzById(id);
    }

    @Override
    public Clazzs getInfoById(Integer id) {
        return ClazzMapper.getInfoById(id);
    }

    @Override
    public void updateClazz(Clazzs clazzs) {
        clazzs.setUpdateTime(LocalDateTime.now());
        ClazzMapper.updateClazz(clazzs);
    }

    @Override
    public List<Clazzs> alllist() {
        return  ClazzMapper.alllist();
    }
}
