package com.spring.inventraapi;

import org.springframework.boot.SpringApplication;

public class TestInventraApiApplication {

    public static void main(String[] args) {
        SpringApplication.from(InventraApiApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
