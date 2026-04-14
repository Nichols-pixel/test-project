package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    public List<Student> pageList(StudentQueryParam studentQueryParam);

    void insertStudent(Student student);

//    @Delete("delete from student where id = #{id}")
    void deleteStudentById(List<Integer> ids);

    @Select("select * from student where id = #{id}")
    Student getInfoById(Integer id);

    void updateStudent(Student student);

    @Update("update student set violation_count = violation_count + 1," +
            "violation_score = violation_score + #{score} " +
            "where id = #{id}")
    void updateStudentViolation(Integer id, Short score);

    @MapKey("name")
    List<Map<String, Object>> getstudentDegreeData();
    @MapKey("pos")
    List<Map<String,Object>> getstudentCountData();
}
