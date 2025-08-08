package com.ryan.server;

import com.ryan.server.service.UserService;
import org.apache.dubbo.common.extension.ExtensionLoader;
import org.apache.dubbo.config.spring.context.annotation.EnableDubboConfig;
import org.apache.dubbo.rpc.model.ApplicationModel;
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
@EnableDubboConfig
@SpringBootApplication
public class DubboServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DubboServerApplication.class, args);
    }

    public void temp() {
        ApplicationModel applicationModel = ApplicationModel.defaultModel();
        ExtensionLoader<UserService> extensionLoader = applicationModel.getExtensionLoader(UserService.class);
        UserService userService1 = extensionLoader.getExtension("userService");
        System.out.println(userService1.hashCode());

        UserService userService2 = extensionLoader.getExtension("userService");
        System.out.println(userService2.hashCode());
    }

}
