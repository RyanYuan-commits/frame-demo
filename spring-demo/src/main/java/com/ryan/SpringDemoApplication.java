package com.ryan;


import com.ryan.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import javax.annotation.Resource;

/**
 * @author wenshuiqing
 * @description SpringDemo 应用启动类
 * @date 2025-08-05 16:45
 */
@EnableAspectJAutoProxy(
        exposeProxy = true,
        proxyTargetClass = true
)
@SpringBootApplication
public class SpringDemoApplication implements CommandLineRunner {

    @Resource
    UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(SpringDemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println(userService);
        System.out.println(userService.queryUserId("ryan"));
        System.out.println(userService.queryUserName(10086L));
        try {
            userService.testThrowable();
        } catch (Exception ignore) {}
    }

}

