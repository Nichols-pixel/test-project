package com.itheima.service;

import com.itheima.pojo.Clazzs;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> pagelist(StudentQueryParam studentQueryParam);


    void insertStudent(Student student);

    void deleteStudentById(List<Integer> ids);

    Student getInfoById(Integer id);

    void updateStudent(Student student);

    void updateStudentViolation(Integer id, Short score);
}
