package com.ryan.client;

import com.ryan.server.service.UserService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.rpc.RpcContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ImportResource;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-15 14:26
 **/
@ImportResource({"classpath:dubbo-client.xml"})
@SpringBootApplication
@ComponentScan(basePackages = "com.ryan.client")
public class DubboConsumerApplication implements CommandLineRunner {

    @Resource
    private ApplicationContext context;

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(DubboConsumerApplication.class);
        app.setDefaultProperties(Collections.singletonMap("server.port", "9999"));
        app.run(args);
    }

    @Override
    public void run(String... args) {
        UserService bean = context.getBean(UserService.class);
        bean.queryUserName();
    }
    
}
