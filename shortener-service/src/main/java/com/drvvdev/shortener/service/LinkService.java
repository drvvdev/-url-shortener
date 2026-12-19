package com.drvvdev.shortener.service;

import com.drvvdev.shortener.dto.CreateLinkRequest;
import com.drvvdev.shortener.dto.LinkResponse;
import com.drvvdev.shortener.entity.Link;
import com.drvvdev.shortener.exception.LinkExpiredException;
import com.drvvdev.shortener.exception.LinkNotFoundException;
import com.drvvdev.shortener.repository.LinkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service // Регистрирует класс как компонент бизнес-логики Spring
@RequiredArgsConstructor // Создаёт конструктор для обязательных final-полей
public class LinkService {
    private final LinkRepository linkRepository;
    private final LinkCacheService linkCacheService;
    // Предоставляет доступ к поиску ссылок через кэш Redis
    public LinkResponse createLink(CreateLinkRequest request) {
        String shortCode = UUID.randomUUID().toString().substring(0,8);
        // Генерирует случайный UUID, преобразует его в строку
        // и берёт первые 8 символов для короткого кода ссылки
        Link link = new Link(null, shortCode,
                request.getOriginalUrl(), 0,
                LocalDateTime.now(), request.getExpiresAt());
        // Создаём объект ссылки и заполняем его данными
        linkRepository.save(link);
        return new LinkResponse(link.getShortCode(),
                "http://localhost:8080/" + shortCode, link.getOriginalUrl(),
                link.getClicks(),link.getCreatedAt(),link.getExpiresAt());
        // Создаём DTO из данных ссылки и возвращаем его клиенту
    }
    public String redirect(String shortCode) {
        // Находит ссылку, проверяет срок действия,
// увеличивает счётчик переходов и возвращает исходный URL
        LinkResponse link = linkCacheService.findByShortCode(shortCode);
        if (link.getExpiresAt() != null &&
            link.getExpiresAt().isBefore(LocalDateTime.now())) {
            // Проверяем, установлен ли срок действия и истёк ли он
            throw new LinkExpiredException(shortCode); 
        }
        linkRepository.incrementClicks(shortCode);
        return link.getOriginalUrl();
    }
    public LinkResponse getLink (String shortCode) {
       Link link = linkRepository.findByShortCode(shortCode)
               .orElseThrow(() -> new LinkNotFoundException(shortCode));
        return new LinkResponse(link.getShortCode(),
                "http://localhost:8080/" + shortCode, link.getOriginalUrl(),
                link.getClicks(),link.getCreatedAt(),link.getExpiresAt());
        // Создаём DTO из данных ссылки и возвращаем его клиенту
    }
    @CacheEvict(value = "links", key = "#shortCode")
    public void deleteLink(String shortCode) {
        Link link = linkRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new LinkNotFoundException(shortCode));
        // Находим ссылку по короткому коду
// Если ссылка отсутствует, выбрасываем исключение
        linkRepository.delete(link);
    }
    public int 	getStats(String shortCode) {
        Link link = linkRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new LinkNotFoundException(shortCode));
        return link.getClicks();
        // Получает количество переходов, тип int
        // Возвращаем количество переходов по найденной ссылке
    }
}
