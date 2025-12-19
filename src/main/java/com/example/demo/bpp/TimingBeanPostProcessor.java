package com.example.demo.bpp;

import com.example.demo.annotation.Timed;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

@Component
public class TimingBeanPostProcessor implements BeanPostProcessor {

    private final Map<String, Class<?>> beanClasses = new HashMap<>();

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        Class<?> beanClass = bean.getClass();
        if (beanClass.isAnnotationPresent(Timed.class)) {
            beanClasses.put(beanName, beanClass);
        }
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        Class<?> beanClass = beanClasses.get(beanName);
        if (beanClass != null) {
            System.out.println("BPP (Timing): Creating proxy for '" + beanName + "'");
            return Proxy.newProxyInstance(
                    beanClass.getClassLoader(),
                    beanClass.getInterfaces(),
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                            System.out.println(">>> Starting method: " + method.getName());
                            long start = System.nanoTime();
                            try {
                                return method.invoke(bean, args);
                            } finally {
                                long end = System.nanoTime();
                                System.out.println("<<< Method " + method.getName() + " took " + (end - start) + " ns");
                            }
                        }
                    }
            );
        }
        return bean;
    }
}
