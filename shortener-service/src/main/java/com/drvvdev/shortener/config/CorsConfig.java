package com.drvvdev.shortener.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // Обозначает класс с настройками Spring
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
// Применяем настройки ко всем адресам нашего API
                .allowedOrigins("*")
                // Разрешаем запросы с любых источников для учебного проекта
                .allowedMethods("GET", "POST", "DELETE");
        // Разрешаем указанные HTTP-методы
    }
}
