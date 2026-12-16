package com.drvvdev.shortener.dto;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;
import java.time.LocalDateTime;
@Getter // Генерирует геттеры
@Setter // Генерирует сеттеры
public class CreateLinkRequest {
    @NotBlank // Запрещает пустую строку, пробелы и null
    @URL // Проверяет корректность формата URL
    private String originalUrl;
    private LocalDateTime expiresAt;

}
