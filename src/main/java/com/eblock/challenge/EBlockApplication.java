package com.eblock.challenge;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class EBlockApplication {

    public static void main(String[] args) {
        new SpringApplicationBuilder(EBlockApplication.class).run(args);
    }
}
