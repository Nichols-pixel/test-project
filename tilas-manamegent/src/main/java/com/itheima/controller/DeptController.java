package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.net.http.HttpRequest;
import java.time.LocalDateTime;
import java.util.List;
@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

//    private  static  final Logger log= LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptService deptService;
//    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping
    public Result list(){
        System.out.println("depts list");
        List<Dept> list = deptService.findAll();
        return Result.success(list);
    }

    @GetMapping(value = "/{id}")
    public Result listById(@PathVariable Integer id){
        System.out.println("ID:"+id);
        Dept dept = deptService.findById(id);
        return Result.success(dept);
    }
//    @DeleteMapping(value = "/depts")
//    public Result delete(HttpServletRequest request){
//        String idStr = request.getParameter("id");
//        int id =  Integer.parseInt(idStr);
//        System.out.println("depts delete:"+id);
//        return Result.success();
//    }
    @DeleteMapping
    public Result delete(Integer id){
        System.out.println("depts delete:"+id);
        deptService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result addByName(@RequestBody Dept dept){
        deptService.addByName(dept);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody Dept dept){
        System.out.println("depts update:"+dept);
        deptService.updateDept(dept);
        return Result.success();
    }
}
