package com.ryan;

import java.util.ServiceLoader;

/**
 * @author wenshuiqing
 * @description ServiceLoader 测试
 * @date 2025-08-04 20:05
 */
public class ServiceLoaderMain {

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            ServiceLoader<FactoryInterface> load = ServiceLoader.load(FactoryInterface.class,
                    ServiceLoaderMain.class.getClassLoader());
            for (FactoryInterface factoryInterface : load) {
                factoryInterface.doSomething();
            }
        }
    }

}
