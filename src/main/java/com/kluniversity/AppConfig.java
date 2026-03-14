package com.kluniversity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {
        Student s = new Student();
        // Setter Injection
        s.setCourse("B.Tech CSE");
        s.setYear(2);
        return s;
    }
}