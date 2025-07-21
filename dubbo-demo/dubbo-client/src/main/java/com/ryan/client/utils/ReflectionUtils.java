package com.ryan.client.utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-17 17:31
 **/
public class ReflectionUtils {

    public static Method findMethod(Class<?> clazz, String mtdName) {
        Method[] methods = clazz.getMethods();
        for (Method method : methods) {
            if (method.getName().equals(mtdName)) {
                return method;
            }
        }
        return null;
    }

    public static Object invoke(Object obj, Method method, Object[] args) throws Exception {
        return method.invoke(obj, args);
    }

}
