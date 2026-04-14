package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.Clazzs;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper StudentMapper;

    @Override
    public void updateStudent(Student student) {
        StudentMapper.updateStudent( student);
    }

    @Override
    public void updateStudentViolation(Integer id, Short score) {
        StudentMapper.updateStudentViolation(id,score);
    }

    @Override
    public PageResult<Student> pagelist(StudentQueryParam studentQueryParam) {
        //设置分页参数
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());
        //执行查询
        List<Student> studentsList = StudentMapper.pageList(studentQueryParam);
        //解析查询结果，并封装
        Page<Student> p = (Page<Student>) studentsList;
        return new PageResult<Student>(p.getTotal(),p.getResult());
    }

    @Override
    public void insertStudent(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        student.setViolationCount((short) 0);
        student.setViolationScore((short) 0);
        StudentMapper.insertStudent(student);
    }

    @Override
    public void deleteStudentById(List<Integer> ids) {
        StudentMapper.deleteStudentById(ids);
    }

    @Override
    public Student getInfoById(Integer id) {
        return StudentMapper.getInfoById(id);
    }
}
