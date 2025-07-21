package com.ryan.client.controller;

import com.alibaba.fastjson.JSON;
import org.apache.dubbo.config.ApplicationConfig;
import org.apache.dubbo.config.ReferenceConfig;
import org.apache.dubbo.config.RegistryConfig;
import org.apache.dubbo.config.bootstrap.DubboBootstrap;
import org.apache.dubbo.rpc.RpcContext;
import org.apache.dubbo.rpc.service.GenericService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author wenshuiqing
 * @description 泛化调用 Controller
 * @creat 2025-07-17 20:06
 **/
@RestController
@RequestMapping("/facade/general")
public class GeneralizedController {

    @RequestMapping("/gateway/{className}/{mtdName}/{parType}/request")
    public String queryUserName(@PathVariable String clsName, @PathVariable String mtdName,
                                @PathVariable String parType, @RequestBody Object reqParam) {
        return commandInvoke(clsName, mtdName, parType, reqParam);
    }

    private static String commandInvoke(String clsName, String mtdName, String parType, Object reqParam) {
        ReferenceConfig<GenericService> referenceConfig = createReferenceConfig(clsName);

        GenericService genericService = referenceConfig.get();
        Object o = genericService.$invoke(
                mtdName,
                new String[]{parType},
                new Object[]{JSON.parseObject(reqParam.toString(), Map.class)}
        );

        return JSON.toJSONString(o);
    }

    private static ReferenceConfig<GenericService> createReferenceConfig(String clsName) {
        DubboBootstrap dubboBootstrap = DubboBootstrap.getInstance();

        ApplicationConfig applicationConfig = new ApplicationConfig();
        applicationConfig.setName(dubboBootstrap.getApplicationModel().getApplicationName());

        // 设置注册中心的地址
        String address = dubboBootstrap.getConfigManager()
                .getRegistries()
                .iterator()
                .next()
                .getAddress();
        RegistryConfig registryConfig = new RegistryConfig(address);
        ReferenceConfig<GenericService> referenceConfig = new ReferenceConfig<>();
        referenceConfig.setApplication(applicationConfig);
        referenceConfig.setRegistry(registryConfig);
        referenceConfig.setInterface(clsName);

        referenceConfig.setGeneric(true);
        referenceConfig.setTimeout(5000);

        return referenceConfig;
    }

}
