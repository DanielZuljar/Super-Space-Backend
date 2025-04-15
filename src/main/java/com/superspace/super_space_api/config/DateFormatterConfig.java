package com.superspace.super_space_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Configuration
public class DateFormatterConfig {

    @Bean
    public DateTimeFormatter DateFormatter(){
        return DateTimeFormatter.ofPattern("yyyy-MM-dd|HH:mm:ss").withZone(ZoneId.systemDefault());
    }
}
