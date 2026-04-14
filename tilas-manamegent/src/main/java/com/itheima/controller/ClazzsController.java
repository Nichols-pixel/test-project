package com.itheima.controller;

import com.itheima.pojo.*;
import com.itheima.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzsController {
    @Autowired
    private ClazzService clazzsService;

    @GetMapping
    public Result pagelist(ClazzsQueryParam ClaQueryParam){
        log.info("分页查询：{}",ClaQueryParam);
        PageResult<Clazzs> pageResult = clazzsService.pagelist(ClaQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result insertClazz(@RequestBody Clazzs clazzs){
        log.info("新增员工：{}",clazzs);
        clazzsService.insertClazz(clazzs);
        return Result.success();
    }
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除员工：{}",id);
        clazzsService.deleteClazzById(id);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfoById(@PathVariable Integer id){
        log.info("查询员工：{}",id);
        Clazzs clazzs = clazzsService.getInfoById(id);
        return Result.success(clazzs);
    }

    @PutMapping
    public Result update(@RequestBody Clazzs clazzs){
        log.info("修改员工：{}",clazzs);
        clazzsService.updateClazz(clazzs);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("查询所有员工");
        List<Clazzs> list = clazzsService.alllist();
        return Result.success(list);
    }
}
