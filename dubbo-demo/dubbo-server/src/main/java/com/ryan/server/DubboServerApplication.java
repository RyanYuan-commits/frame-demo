package com.ryan.server;

import com.ryan.server.service.UserService;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ImportResource;

import javax.annotation.Resource;
import java.util.Collections;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-13 10:31
 **/
@ImportResource({"classpath:dubbo-server.xml"})
@SpringBootApplication
public class DubboServerApplication {

    public static void main(String[] args) {
        System.out.println(LoggerFactory.getILoggerFactory().getClass().getName());
        SpringApplication app = new SpringApplication(DubboServerApplication.class);
        app.setDefaultProperties(Collections.singletonMap("server.port", "8081"));
        app.run(args);
    }

}
