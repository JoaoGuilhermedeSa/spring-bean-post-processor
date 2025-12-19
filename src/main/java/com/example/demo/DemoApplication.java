package com.example.demo;

import com.example.demo.service.MyService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(MyService myService) {
        return args -> {
            System.out.println("\n--- Application Started ---");
            System.out.println("Calling doSomething()...");
            myService.doSomething();
            
            System.out.println("\nCalling sayHello()...");
            myService.sayHello();
            System.out.println("--- Application Finished ---\n");
        };
    }
}
