package com.ryan;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @author wenshuiqing
 * @description Spring 启动类
 * @date 2025-07-28 22:43
 */
@SpringBootApplication
public class SpringWebDemoApplication {

    public static void main(String[] args) {
        Thread.currentThread().getName();
        SpringApplication.run(SpringWebDemoApplication.class, args);
    }

}
