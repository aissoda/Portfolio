package com.arhnstech.administrate;


import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class TestModularity {

    @Test
    void verifyModuleStructure() {
        ApplicationModules modules = ApplicationModules.of(AppBase.class);
        modules.forEach(System.out::println);
        modules.verify();
    }

}
