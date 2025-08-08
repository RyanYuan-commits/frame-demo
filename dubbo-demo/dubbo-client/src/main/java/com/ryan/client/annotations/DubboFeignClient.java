package com.ryan.client.annotations;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author wenshuiqing
 * @description
 * @date 2025-08-04 13:56
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface DubboFeignClient {

    Class<?> remoteClass() default void.class;

    boolean needResultJudge() default false;

}
