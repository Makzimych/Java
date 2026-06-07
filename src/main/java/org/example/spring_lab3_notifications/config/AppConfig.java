package org.example.spring_lab3_notifications.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example.spring_lab3_notifications") // Сканируем наш базовый пакет
public class AppConfig {
    // Никаких @Bean методов тут уже нет
}