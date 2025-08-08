package com.ryan.controller;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author wenshuiqing
 * @description 跨域请求测试 Controller
 * @date 2025-07-28 22:43
 */
@RestController
@RequestMapping("/cors")
public class CorsTestController {

    @GetMapping("/test")
    @CrossOrigin(origins = "http://localhost:8080") // 指定允许的源
    public String test() {
        return "success!";
    }

}
