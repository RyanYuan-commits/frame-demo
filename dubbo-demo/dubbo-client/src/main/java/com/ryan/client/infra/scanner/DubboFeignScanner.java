package com.ryan.client.infra.scanner;


import com.ryan.client.annotations.DubboFeignClient;
import com.ryan.client.infra.factory.DubboClientFactoryBean;
import org.springframework.beans.factory.annotation.AnnotatedBeanDefinition;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.support.AbstractBeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.GenericBeanDefinition;
import org.springframework.context.annotation.ClassPathBeanDefinitionScanner;

import org.springframework.core.type.AnnotationMetadata;
import org.springframework.lang.NonNull;

import java.util.Map;
import java.util.Set;

/**
 * @author wenshuiqing
 * @description DubboFeignClient 注解扫描器
 * @date 2025-08-04 14:06
 */
public class DubboFeignScanner extends ClassPathBeanDefinitionScanner {

    private final DubboClientFactoryBean<?> factoryBean = new DubboClientFactoryBean<>();

    public DubboFeignScanner(BeanDefinitionRegistry registry) {
        super(registry);
    }

    @Override
    @NonNull
    protected Set<BeanDefinitionHolder> doScan(@NonNull String... basePackages) {
        Set<BeanDefinitionHolder> beanDefinitionHolders = super.doScan(basePackages);
        if (beanDefinitionHolders.isEmpty()) {
            return beanDefinitionHolders;
        }
        processBeanDefinitions(beanDefinitionHolders);
        return beanDefinitionHolders;
    }

    @Override
    protected boolean isCandidateComponent(AnnotatedBeanDefinition beanDefinition) {
        AnnotationMetadata metadata = beanDefinition.getMetadata();
        if (!(metadata.isInterface() && metadata.isIndependent())) {
            return false;
        }
        Map<String, Object> annotationAttributes = metadata
                .getAnnotationAttributes(DubboFeignClient.class.getName());

        if (annotationAttributes == null) {
            return false;
        }

        return annotationAttributes.get("remoteClass") != void.class;
    }

    private void processBeanDefinitions(Set<BeanDefinitionHolder> holders) {
        GenericBeanDefinition definition;
        for (BeanDefinitionHolder holder : holders) {
            definition = (GenericBeanDefinition) holder.getBeanDefinition();

            Class<?> beanclass = definition.getBeanClass();
            definition.getConstructorArgumentValues().addGenericArgumentValue(beanclass);
            definition.setBeanClass(factoryBean.getClass());
            definition.setAutowireMode(AbstractBeanDefinition.AUTOWIRE_BY_TYPE);
        }
    }

}
