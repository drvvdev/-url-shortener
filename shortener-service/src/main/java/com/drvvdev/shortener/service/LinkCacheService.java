package com.drvvdev.shortener.service;
import com.drvvdev.shortener.dto.LinkResponse;
import com.drvvdev.shortener.entity.Link;
import com.drvvdev.shortener.exception.LinkNotFoundException;
import com.drvvdev.shortener.repository.LinkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;

@Service
@RequiredArgsConstructor
public class LinkCacheService {
    private final LinkRepository linkRepository;
    @Cacheable(value = "links", key = "#shortCode")
    public LinkResponse findByShortCode(String shortCode) {
       Link link = linkRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new LinkNotFoundException(shortCode));
       return new LinkResponse(link.getShortCode(),
               "http://localhost:8080/" + shortCode, link.getOriginalUrl(),
               link.getClicks(),link.getCreatedAt(),link.getExpiresAt());

    }

}
