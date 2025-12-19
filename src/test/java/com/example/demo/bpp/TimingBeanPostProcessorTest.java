package com.example.demo.bpp;

import com.example.demo.annotation.Timed;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

import static org.assertj.core.api.Assertions.assertThat;

class TimingBeanPostProcessorTest {

    @Test
    void postProcessAfterInitialization_shouldCreateProxy_whenAnnotated() {
        TimingBeanPostProcessor bpp = new TimingBeanPostProcessor();
        TestService bean = new TestServiceImpl();

        // Simulate Spring's behavior: BPP sees the bean in 'before' and 'after' phases
        bpp.postProcessBeforeInitialization(bean, "testService");
        Object processedBean = bpp.postProcessAfterInitialization(bean, "testService");

        assertThat(Proxy.isProxyClass(processedBean.getClass())).isTrue();
        assertThat(processedBean).isInstanceOf(TestService.class);
    }

    @Test
    void postProcessAfterInitialization_shouldNotCreateProxy_whenNotAnnotated() {
        TimingBeanPostProcessor bpp = new TimingBeanPostProcessor();
        TestService bean = new TestServiceImplNoAnnotation();

        bpp.postProcessBeforeInitialization(bean, "testService");
        Object processedBean = bpp.postProcessAfterInitialization(bean, "testService");

        assertThat(Proxy.isProxyClass(processedBean.getClass())).isFalse();
        assertThat(processedBean).isSameAs(bean);
    }

    interface TestService {
        void doSomething();
    }

    @Timed
    static class TestServiceImpl implements TestService {
        @Override
        public void doSomething() {}
    }

    static class TestServiceImplNoAnnotation implements TestService {
        @Override
        public void doSomething() {}
    }
}
