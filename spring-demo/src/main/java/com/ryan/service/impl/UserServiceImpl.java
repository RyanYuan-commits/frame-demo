package com.ryan.service.impl;


import com.ryan.service.UserService;
import org.springframework.stereotype.Service;

/**
 * @author wenshuiqing
 * @description UserService 实现类
 * @date 2025-08-05 16:50
 */
@Service
public class UserServiceImpl implements UserService {

    @Override
    public String queryUserName(Long uId) {
        System.out.println("queryUserName: " + uId);
        return "Ryan";
    }

    @Override
    public Long queryUserId(String name) {
        System.out.println("queryUserId: " + name);
        return 10086L;
    }

    @Override
    public void testThrowable() throws Exception {
        throw new Exception("testThrowable");
    }

}
