package com.drvvdev.shortener.dto;
import lombok.Getter;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
@Getter // Позволяет получать значения полей
@AllArgsConstructor // Создаёт конструктор со всеми полями
public class LinkResponse {
    private String shortCode;
    private String shortUrl;
    private String originalUrl;
    private int clicks;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;


}
