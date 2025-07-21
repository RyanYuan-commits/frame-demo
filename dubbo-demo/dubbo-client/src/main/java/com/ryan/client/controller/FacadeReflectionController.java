package com.ryan.client.controller;

import com.ryan.client.utils.ReflectionUtils;
import com.ryan.server.service.UserService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Method;

/**
 * @author wenshuiqing
 * @description 反射泛化调用 Controller
 * @creat 2025-07-16 21:59
 **/
@RestController
@RequestMapping("/facade/ref")
public class FacadeReflectionController {

//    @DubboReference(check = false, methods = {
//            @org.apache.dubbo.config.annotation.Method(name = "queryUserName", timeout = 5000)
//    })
//    private UserService userService;

    @GetMapping("/queryUserName")
//    public String queryUserName() {
//        return commonInvoke(userService, "queryUserName", null);
//    }

    public static String commonInvoke(Object reqObj, String mtdName, Object[] reqParam) {
        Method method = ReflectionUtils.findMethod(reqObj.getClass(), mtdName);
        if (method == null) {
            return "404 not found";
        }
        method.setAccessible(true);
        try {
            return (String) ReflectionUtils.invoke(reqObj, method, reqParam);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
