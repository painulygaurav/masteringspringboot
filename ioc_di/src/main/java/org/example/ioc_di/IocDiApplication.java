package org.example.ioc_di;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IocDiApplication {

    public IocDiApplication(){
        System.out.println("Inside IocDiApplication Constructor");
    }

    public static void main(String[] args) {
        SpringApplication.run(IocDiApplication.class, args);
    }

}
