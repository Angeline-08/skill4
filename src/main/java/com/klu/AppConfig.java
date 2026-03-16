package com.klu;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {
        Student s = new Student();
        s.setCourse("Chemistry");
        s.setYear("2026");
        return s;
    }
}
