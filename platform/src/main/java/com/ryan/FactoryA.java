package com.ryan;


/**
 * @author wenshuiqing
 * @description
 * @date 2025-08-04 20:23
 */
public class FactoryA implements FactoryInterface {


    @Override
    public void doSomething() {
        System.out.println(this.hashCode());
    }
}
