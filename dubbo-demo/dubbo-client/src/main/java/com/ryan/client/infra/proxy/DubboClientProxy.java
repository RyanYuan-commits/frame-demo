package com.ryan.client.infra.proxy;


import com.ryan.client.annotations.DubboFeignClient;
import org.springframework.context.ApplicationContext;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/**
 * @author wenshuiqing
 * @description Dubbo Client 代理类
 * @date 2025-08-04 15:04
 */
public class DubboClientProxy<T> implements InvocationHandler {

    private ApplicationContext appCtx;

    private Class<T> declaringClass;

    public DubboClientProxy(ApplicationContext appCtx, Class<T> declaringClass) {
        this.appCtx = appCtx;
        this.declaringClass = declaringClass;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        DubboFeignClient annotation = declaringClass.getAnnotation(DubboFeignClient.class);
        Class<?> remoteClass = annotation.remoteClass();
        return null;
    }

}
