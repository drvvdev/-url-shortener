package com.drvvdev.shortener.controller;

import com.drvvdev.shortener.dto.CreateLinkRequest;
import com.drvvdev.shortener.dto.LinkResponse;
import com.drvvdev.shortener.service.LinkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.drvvdev.shortener.service.RateLimitService;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;

@RestController // Принимает HTTP-запросы и возвращает ответы клиенту
@RequestMapping("/api/links") // Общий адрес эндпоинтов для работы со ссылками
@RequiredArgsConstructor // Создаёт конструктор для внедрения сервиса
public class LinkController {
    private final LinkService linkService;
    private final RateLimitService rateLimitService;

    @PostMapping
    public ResponseEntity<LinkResponse> create(@Valid @RequestBody CreateLinkRequest request,
                                               HttpServletRequest httpRequest) {
        String ip = httpRequest.getRemoteAddr();
        if (rateLimitService.isRateLimited(ip)) {
           return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }
        LinkResponse response = linkService.createLink(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
        // Принимаем запрос на создание короткой ссылки,
        // вызываем сервис и возвращаем результат со статусом 201
    }
    		@GetMapping("/{shortCode}")
            public ResponseEntity<LinkResponse> getLink(@PathVariable("shortCode") String shortCode) {
                LinkResponse response = linkService.getLink(shortCode);
                return new ResponseEntity<>(response, HttpStatus.OK);
                // Получаем информацию о ссылке через сервис
                // и возвращаем данные клиенту со статусом 200
            }
    @DeleteMapping("/{shortCode}")
    public ResponseEntity<Void> deleteLink(	@PathVariable("shortCode") String shortCode) {
         linkService.deleteLink(shortCode);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        // Удаляем ссылку через сервис
        // Возвращаем статус 204 без тела ответа
    }
    @GetMapping("/{shortCode}/stats")
    public ResponseEntity<Map<String, Integer>> getStats(@PathVariable("shortCode") String shortCode) {
       int clicks = linkService.getStats(shortCode);
       Map<String, Integer> response = Map.of("clicks", clicks);
       return new ResponseEntity<>(response, HttpStatus.OK);
    }


}

