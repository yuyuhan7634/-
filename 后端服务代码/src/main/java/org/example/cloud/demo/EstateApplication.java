package org.example.cloud.demo;

import org.springframework.boot.SpringApplication;//用于启动 Spring Boot 项目
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling; 

@SpringBootApplication//用于标记这是一个 Spring Boot 应用的主启动类。
@EnableScheduling//用于开启定时任务功能。支持月底自动分房、定时生成房租账单
public class EstateApplication {
    public static void main(String[] args) {
        SpringApplication.run(EstateApplication.class, args);
    }
}