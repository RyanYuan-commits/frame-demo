package com.ryan;


/**
 * @author wenshuiqing
 * @description test
 * @date 2025-07-30 20:30
 */
public class ClassLoaderFaultInjector {

    private static ClassLoaderFaultInjector instance = new ClassLoaderFaultInjector();

    public static ClassLoaderFaultInjector get() {
        return instance;
    }

    public void NNDestroy(){}

    public static void set(ClassLoaderFaultInjector injector) {
        instance = injector;
    }

}
