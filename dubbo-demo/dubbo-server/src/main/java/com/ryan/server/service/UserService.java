package com.ryan.server.service;

import org.apache.dubbo.common.extension.SPI;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-15 13:47
 **/
@SPI
public interface UserService {

    String queryUserName();

}
