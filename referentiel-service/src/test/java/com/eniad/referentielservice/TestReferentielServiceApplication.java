package com.eniad.referentielservice;

import org.springframework.boot.SpringApplication;

public class TestReferentielServiceApplication {

    public static void main(String[] args) {
        SpringApplication.from(ReferentielServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
