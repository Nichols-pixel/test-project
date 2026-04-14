package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

@Slf4j
@RestController
public class UploadControlller {
    //本地磁盘存储方式
//    @PostMapping("/upload")
//    public Result upload(String  name, Integer  age, MultipartFile  file) throws IOException {
//        log.info("上传：{},{},{}",name,age,file);
//        //获取原始文件名 file.getOriginalFilename()
//        String originalFilename = file.getOriginalFilename();
//        String newFileName = LocalDate.now()+"-"+ UUID.randomUUID().toString() +"-"+originalFilename.substring(originalFilename.lastIndexOf("."));
//        //保存文件
//        file.transferTo(new File("E:/tilas/files/"+newFileName));
//        return Result.success();
//    }

    //阿里云OSS存储方式
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile  file) throws Exception {
        log.info("上传：{}",file.getOriginalFilename());
        String url = aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
        log.info("返回url：{}",url);
        return Result.success(url);
    }
}
