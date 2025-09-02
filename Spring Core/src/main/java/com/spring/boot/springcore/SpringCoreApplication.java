package com.spring.boot.springcore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringCoreApplication {

    public static void main(String[] args) {

        ApplicationContext applicationcontext=SpringApplication.run(SpringCoreApplication.class, args);

        Alien obj=(Alien)applicationcontext.getBean(Alien.class);
        obj.code();
    }

}
