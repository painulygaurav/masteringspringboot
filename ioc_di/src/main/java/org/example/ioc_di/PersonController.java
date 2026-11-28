package org.example.ioc_di;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class PersonController {

    /**
     * There are two pillars of spring boot.
     * IOC - Inversion of Control
     * Phenomenon in which spring boot creates an object for you instead of you creating it by yourself.
     * It will also manage the lifecycle of object throughout the spring application.
     * Spring boot doesn't create objects for all the classes, it will create object for only those classes which have @Component annotation on top
     * of it either directly or indirectly.
     *
     * @RestController inherits from @Controller, and it inherits from @Component
     * So PersonController indirectly has @Component annotation.
     *
     * @SpringbootApplication --> SpringbootConfiguration --> Configuration --> Component
     * Which means there will be an object of IocDiApplication, which also means if I put a log in the default
     * constructor of IocDiApplication class I will see that log when I run the Spring boot application.
     *
     * One additional log you will see is "Creating shared instance of singleton bean 'iocDiApplication'"
     * Let's understand the meaning of above line:
     * Springboot creates one single object of IocDiApplication of any class that has @Component annotation.
     * Singleton bean - Single object created by springboot
     * Shared instance - The object created by spring boot will be used across all the other classes in case there's a need
     *
     * Does Spring boot creates a bean/object using default constructor?
     *
     * These objects are being created before the application has started because the moment application starts
     * it is usable by any consumer and at that time these objects must be created.
     *
     * When Springboot creates an object it is created
     *
     *
     */
    private final Map<String, Person> person;


    public PersonController() {
        this.person = new HashMap<>();
        this.person.put("1", new Person("Gaurav", "Painuly"));
        this.person.put("2", new Person("Shekhar", "Painuly"));
    }

    @GetMapping("/person/all")
    public List<Person> getAll() {
        return person.values().stream().collect(Collectors.toList());
    }
}
