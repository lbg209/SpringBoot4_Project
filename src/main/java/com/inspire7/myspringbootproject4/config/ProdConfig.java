package com.inspire7.myspringbootproject4.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("prod")
@Configuration
public class ProdConfig {

    @Bean
    public CustomVO customVO() {
        return CustomVO.builder()
                .mode("prod")
                .rate(1.8)
                .build();
    }
}
