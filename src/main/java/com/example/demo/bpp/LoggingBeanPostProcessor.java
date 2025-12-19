package com.example.demo.bpp;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class LoggingBeanPostProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        // Filter to avoid noise from framework beans
        if (beanName.startsWith("myService")) {
            System.out.println("BPP (Logging): Before Initialization of '" + beanName + "'");
        }
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (beanName.startsWith("myService")) {
            System.out.println("BPP (Logging): After Initialization of '" + beanName + "'");
        }
        return bean;
    }
}
