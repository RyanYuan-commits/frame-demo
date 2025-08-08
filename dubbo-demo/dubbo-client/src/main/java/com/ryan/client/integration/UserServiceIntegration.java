package com.ryan.client.integration;


import com.ryan.client.annotations.DubboFeignClient;
import org.apache.dubbo.config.annotation.Method;

/**
 * @author wenshuiqing
 * @description UserService 聚合类
 * @date 2025-08-04 15:30
 */
@DubboFeignClient(
        remoteClass = com.ryan.server.service.UserService.class,
        needResultJudge = true
)
public interface UserServiceIntegration {

    String queryUserName(String userId);

}
