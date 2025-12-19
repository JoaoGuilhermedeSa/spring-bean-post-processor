package com.example.demo.service;

import com.example.demo.annotation.InjectRandomInt;
import com.example.demo.annotation.Timed;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
@Timed
public class MyServiceImpl implements MyService {

    @InjectRandomInt(min = 10, max = 100)
    private int randomValue;

    public MyServiceImpl() {
        System.out.println("Phase 1: Constructor called");
    }

    @PostConstruct
    public void init() {
        System.out.println("Phase 2: @PostConstruct called. Random value is: " + randomValue);
    }

    @Override
    public void doSomething() {
        System.out.println("Doing something with random value: " + randomValue);
        try {
            Thread.sleep(randomValue);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sayHello() {
        System.out.println("Hello!");
    }
}
