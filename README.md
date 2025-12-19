# Spring Bean Post Processor POC

This project demonstrates the usage of `BeanPostProcessor` (BPP) in Spring Core. It showcases how to intercept bean initialization to modify fields, log lifecycle events, and wrap beans in dynamic proxies.

## Features

The POC includes three distinct `BeanPostProcessor` implementations:

1.  **Field Injection (`InjectRandomIntBeanPostProcessor`)**:
    *   Targets fields annotated with `@InjectRandomInt`.
    *   Generates and injects a random value during the `postProcessBeforeInitialization` phase.
    *   Ensures that the injected value is available for `@PostConstruct` methods.

2.  **Lifecycle Logging (`LoggingBeanPostProcessor`)**:
    *   Logs messages before and after bean initialization.
    *   Demonstrates how to hook into the Spring container's lifecycle.

3.  **Dynamic Proxying (`TimingBeanPostProcessor`)**:
    *   Targets classes annotated with `@Timed`.
    *   Replaces the original bean with a JDK Dynamic Proxy during the `postProcessAfterInitialization` phase.
    *   Intercepts method calls to measure and log execution time.

## Project Structure

```text
src/main/java/com/example/demo/
├── annotation
│   ├── InjectRandomInt.java    # Custom annotation for field injection
│   └── Timed.java              # Custom annotation for timing proxy
├── bpp
│   ├── InjectRandomIntBeanPostProcessor.java # Logic for @InjectRandomInt
│   ├── LoggingBeanPostProcessor.java         # Logic for lifecycle logging
│   └── TimingBeanPostProcessor.java          # Logic for @Timed proxying
├── service
│   ├── MyService.java          # Service interface (required for JDK Proxy)
│   └── MyServiceImpl.java      # Service implementation using the annotations
└── DemoApplication.java        # Spring Boot entry point and demo runner
```

## How to Run

Ensure you have Java 17+ and Maven installed.

```bash
mvn spring-boot:run
```

## Sample Output

When running the application, you will see the following sequence in the logs:

1.  **Phase 1**: Bean Constructor is called.
2.  **BPP Injection**: `InjectRandomIntBeanPostProcessor` injects a value.
3.  **Before Init**: `LoggingBeanPostProcessor` logs the "Before Initialization" event.
4.  **Phase 2**: `@PostConstruct` is called (using the injected value).
5.  **After Init**: `LoggingBeanPostProcessor` logs the "After Initialization" event.
6.  **Proxying**: `TimingBeanPostProcessor` wraps the bean in a proxy.
7.  **Method Execution**: Calls to `myService` methods are timed and logged.

```text
Phase 1: Constructor called
BPP (InjectRandomInt): Injected 37 into bean 'myServiceImpl'
BPP (Logging): Before Initialization of 'myServiceImpl'
Phase 2: @PostConstruct called. Random value is: 37
BPP (Logging): After Initialization of 'myServiceImpl'
BPP (Timing): Creating proxy for 'myServiceImpl'

--- Application Started ---
Calling doSomething()...
>>> Starting method: doSomething
Doing something with random value: 37
<<< Method doSomething took 37308600 ns
```
