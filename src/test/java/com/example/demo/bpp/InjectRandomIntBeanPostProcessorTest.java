package com.example.demo.bpp;

import com.example.demo.annotation.InjectRandomInt;
import org.junit.jupiter.api.Test;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;

import static org.assertj.core.api.Assertions.assertThat;

class InjectRandomIntBeanPostProcessorTest {

    @Test
    void postProcessBeforeInitialization_shouldInjectRandomInt() {
        InjectRandomIntBeanPostProcessor bpp = new InjectRandomIntBeanPostProcessor();
        TestBean bean = new TestBean();

        bpp.postProcessBeforeInitialization(bean, "testBean");

        assertThat(bean.getRandomValue()).isBetween(10, 100);
    }

    static class TestBean {
        @InjectRandomInt(min = 10, max = 100)
        private int randomValue;

        public int getRandomValue() {
            return randomValue;
        }
    }
}
