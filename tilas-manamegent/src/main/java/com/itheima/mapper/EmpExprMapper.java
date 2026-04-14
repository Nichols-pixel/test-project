package com.itheima.mapper;

import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper{
//    @Insert("insert into emp_expr(emp_id,begin,end,company,job,create_time,update_time) values " +)
    void insertEmpExpr(List<EmpExpr> empExprList);

//    @Delete("delete from emp_expr where emp_id in #{ids}")
    void deleteEmpExprByEmpid(List<Integer> ids);
}
