package com.itheima.controller;

import com.itheima.pojo.*;
import com.itheima.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;


    @GetMapping
    public Result pagelist(StudentQueryParam studentQueryParam){
        log.info("分页查询：{}",studentQueryParam);
        PageResult<Student> pageResult = studentService.pagelist(studentQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result insertStudent(@RequestBody Student student){
        log.info("新增学生：{}",student);
        studentService.insertStudent(student);
        return Result.success();
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("删除学生：{}",ids);
        studentService.deleteStudentById(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfoById(@PathVariable Integer id){
        log.info("查询员工：{}",id);
        Student student = studentService.getInfoById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result updateInfo(@RequestBody Student student){
        log.info("更新员工：{}",student);
        studentService.updateStudent(student);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id,@PathVariable Short score){
        log.info("更新学生违纪分数：{},{}",id, score);
        studentService.updateStudentViolation(id,score);
        return Result.success();
    }
}
