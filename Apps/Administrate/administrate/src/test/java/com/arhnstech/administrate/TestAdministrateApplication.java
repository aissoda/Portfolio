package com.arhnstech.administrate;

import org.springframework.boot.SpringApplication;

public class TestAdministrateApplication {

    public static void main(String[] args) {
        SpringApplication.from(AppBase::main).with(TestcontainersConfiguration.class).run(args);
    }

}
