package com.inspire7.myspringbootproject4.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("test")
@Configuration
public class TestConfig {

    @Bean
    public CustomVO customVO() {
        return CustomVO.builder()
                .mode("test")
                .rate(0.7)
                .build();
    }
}
