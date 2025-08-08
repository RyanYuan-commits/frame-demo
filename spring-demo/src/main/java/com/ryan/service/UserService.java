package com.ryan.service;


/**
 * @author wenshuiqing
 * @description UserService 接口
 * @date 2025-08-05 16:49
 */
public interface UserService {

    String queryUserName(Long uId);

    Long queryUserId(String name);

    void testThrowable() throws Exception;

}
