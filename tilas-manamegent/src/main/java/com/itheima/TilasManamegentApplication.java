package com.itheima;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan // 开启springboot对Servlet组件的扫描支持
public class TilasManamegentApplication {

    public static void main(String[] args) {
        SpringApplication.run(TilasManamegentApplication.class, args);
    }

}
