package com.drvvdev.shortener.controller;
import com.drvvdev.shortener.service.LinkService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.net.URI;
@RestController // Принимает HTTP-запросы
@RequiredArgsConstructor // Создаёт конструктор для внедрения сервиса

public class RedirectController {
    private final LinkService linkService;
    // Через этот объект вызываем методы сервиса
    @GetMapping("/{shortCode}") // Принимает запрос по короткой ссылке
    public ResponseEntity<Void> redirect(@PathVariable("shortCode") String shortCode) {
        String originalUrl = linkService.redirect(shortCode);

       return ResponseEntity.status(HttpStatus.FOUND)
                // Сообщаем браузеру, что нужно перейти по другому адресу
                .location(URI.create(originalUrl))
                // Указываем адрес, на который нужно перейти
                .build();
        // Собираем готовый HTTP-ответ

    }




}
