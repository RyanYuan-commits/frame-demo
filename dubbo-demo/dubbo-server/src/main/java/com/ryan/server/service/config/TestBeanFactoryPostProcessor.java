package com.ryan.server.service.config;


import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * @author wenshuiqing
 * @description 测试 BFPP
 * @date 2025-07-31 10:15
 */
@Component
public class TestBeanFactoryPostProcessor implements BeanFactoryPostProcessor, ApplicationContextAware {

    static {
        System.out.println("create");
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        System.out.println("TestBeanFactoryPostProcessor");
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
       System.out.println("TestBeanFactoryPostProcessor setApplicationContext");
    }
}
