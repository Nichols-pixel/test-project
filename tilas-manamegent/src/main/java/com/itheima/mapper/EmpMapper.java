package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    //原始分页查询方式
    // 总记录数
//    @Select("select count(*) from emp ")
//    public  long count();
//    //列表
//    @Select("select e.*,t.name as deptName from emp e " +
//            "left join dept t on e.dept_id = t.id " +
//            "order by e.update_time limit #{start},#{pageSize}")
//    public List<Emp> list(Integer start, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);



//   @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id where e.name like '%#{name}%'and e.gender = #{gender} and (e.entry_date between #{begin} and #{end}) order by e.update_time")
    public List<Emp> list(EmpQueryParam empQueryParam);

    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into emp(username,name,gender,phone," +
            "                       job,salary,image,entry_date,dept_id,create_time,update_time)" +
            "       values(#{username},#{name},#{gender},#{phone}," +
            "              #{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insertEmp(Emp emp);

//    @Delete("delete from emp e where id in #{ids}")
    void deleteEmpById(List<Integer> ids);

//    @Select("select e.*,ee.id ee_id,ee.job deptName from emp e left join emp_expr ee on e.id = ee.emp_id where e.id = #{id}")
    Emp getById(Integer id);
//    @Update("update ")
    void updateById(Emp emp);

    @MapKey("pos")
    List<Map<String,Object>> countEmpJobData();
    @MapKey("name")
    List<Map<String, Object>> countEmpGenderData();

    @Select("select * from emp")
    List<Emp> allList();

    @Select("select * from emp e where e.username = #{username} and e.password = #{password}")
    Emp selectLoginInfo(Emp emp);
}
