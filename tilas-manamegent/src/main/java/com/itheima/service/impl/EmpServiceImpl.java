package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;
    //原始分页查询操作
//    @Override
//    public PageResult<Emp> pagelist(Integer page, Integer pageSize,
//                                    String  name, Integer gender,
//                                    LocalDate begin, LocalDate end) {
//
//        //获取总记录数
//        long count = empMapper.count();
//        //获取列表
//        Integer start = (page - 1) * pageSize;
//        List<Emp> date = empMapper.list(start, pageSize, name, gender, begin, end);
//        //封装对象
//        PageResult<Emp> pageResult = new PageResult<>();
//        pageResult.setTotal(count);
//        pageResult.setRows(date);
//        return pageResult;

    @Override
    public LoginInfo login(Emp emp) {
        Emp empLoginInfo = empMapper.selectLoginInfo(emp);
        //判断，如果用户存在，则封装返回信息
        if (empLoginInfo != null){
            log.info("登录成功，员工信息：{}",empLoginInfo);
            //生成Jwt令牌
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",empLoginInfo.getId());
            claims.put("username",empLoginInfo.getUsername());
            String jwt = JwtUtils.generateToken(claims);
            return new LoginInfo(empLoginInfo.getId(),jwt,empLoginInfo.getUsername(),empLoginInfo.getName());
        }
        // 如果用户名不存在，则返回null
        return null;
    }
//    }

//    基于pageHelper分页查询
    @Override
    public PageResult<Emp> pagelist(EmpQueryParam empQueryParam) {
        //设置分页参数
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //执行查询
        List<Emp> empList = empMapper.list(empQueryParam);
        //解析查询结果，并封装
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void insertEmp(Emp emp) {
        try {
            //保存员工数据
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insertEmp(emp);
            //保存员工工作经验
            List<EmpExpr> empExprList = emp.getExprList();
            if(!CollectionUtils.isEmpty(empExprList)) {
                empExprList.forEach(empExpr -> {
                    empExpr.setEmpId(emp.getId());
                });
                empExprMapper.insertEmpExpr(empExprList);
            }
        } finally {
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工："+emp);
            empLogService.insertLog(empLog);
        }

    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void deleteById(List<Integer> ids) {
        empMapper.deleteEmpById(ids);
        empExprMapper.deleteEmpExprByEmpid(ids);
    }


    @Override
    public Emp getById(Integer id) {
        return empMapper.getById(id);
    }


    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void updateEmp(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        empExprMapper.deleteEmpExprByEmpid(Arrays.asList(emp.getId()));
        List<EmpExpr> empExprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(empExprList)) {
            emp.getExprList().forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.insertEmpExpr(empExprList);
        }
    }

    @Override
    public List<Emp> list() {
        return empMapper.allList();
    }
}
