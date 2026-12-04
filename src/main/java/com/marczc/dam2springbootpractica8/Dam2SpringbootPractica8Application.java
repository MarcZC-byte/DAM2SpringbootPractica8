package com.marczc.dam2springbootpractica8;

import com.marczc.dam2springbootpractica8.test.TestPractica8;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Dam2SpringbootPractica8Application {

    public static void main(String[] args) {
        SpringApplication.run(Dam2SpringbootPractica8Application.class, args);
    }

    @Bean
    public CommandLineRunner run (TestPractica8 tfRunner){
        return args -> {
            tfRunner.ejecutar();
        };
    }

}
