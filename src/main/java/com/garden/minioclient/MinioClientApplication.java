package com.garden.minioclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
public class MinioClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(MinioClientApplication.class, args);
    }

}
