package com.ryan.server.service.impl;

import com.ryan.server.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.rpc.AsyncContext;
import org.apache.dubbo.rpc.RpcContext;
import org.springframework.stereotype.Component;


/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-15 13:52
 **/
@Slf4j
@Component
public class UserServiceImpl implements UserService {

    @Override
    public String queryUserName() {
        log.info("queryUserName");
        AsyncContext asyncContext = RpcContext.startAsync();
        new Thread(() -> {
            asyncContext.write("ryan");
        }).start();
        return null;
    }

}
