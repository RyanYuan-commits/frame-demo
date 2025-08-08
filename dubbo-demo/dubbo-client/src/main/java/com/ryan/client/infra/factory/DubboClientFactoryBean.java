package com.ryan.client.infra.factory;


import com.ryan.client.infra.proxy.DubboClientProxy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.lang.NonNull;

import java.lang.reflect.Proxy;

/**
 * @author wenshuiqing
 * @description Dubbo Client 工厂 Bean
 * @date 2025-08-04 14:28
 */
public class DubboClientFactoryBean<T> implements FactoryBean<T>, ApplicationContextAware {

    private Class<T> interfaceClass;

    private ApplicationContext appCtx;

    public DubboClientFactoryBean() {}

    public DubboClientFactoryBean(Class<T> interfaceClass) {
        this.interfaceClass = interfaceClass;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T getObject() {
        return (T) Proxy.newProxyInstance(interfaceClass.getClassLoader(), new Class[]{interfaceClass},
                new DubboClientProxy<>(appCtx, interfaceClass));
    }

    @Override
    public Class<?> getObjectType() {
        return interfaceClass;
    }

    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
        this.appCtx = applicationContext;
    }

}
