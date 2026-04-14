package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

//分页查询
public interface EmpService {
//    PageResult<Emp> pagelist(Integer page, Integer pageSize,String name, Integer gender, LocalDate begin, LocalDate end);
    PageResult<Emp> pagelist(EmpQueryParam empQueryParam);

    void insertEmp(Emp emp);

    void deleteById(List<Integer> ids);

    Emp getById(Integer id);

    void updateEmp(Emp emp);

    List<Emp> list();

    LoginInfo login(Emp emp);
}
