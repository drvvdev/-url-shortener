package com.drvvdev.shortener.service;
import com.drvvdev.shortener.dto.CreateLinkRequest;
import com.drvvdev.shortener.dto.LinkResponse;
import com.drvvdev.shortener.entity.Link;
import com.drvvdev.shortener.repository.LinkRepository;
import com.drvvdev.shortener.exception.LinkNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
// Подключает Mockito к тестам JUnit
public class LinkServiceTest {
  private   @Mock LinkRepository	linkRepository;
  private   @InjectMocks LinkService	linkService;
    @Test // Обозначает метод как автоматический тест
    void createLinkTest() {
      CreateLinkRequest request = new CreateLinkRequest();
      request.setOriginalUrl("https://youtube.com");
      LinkResponse response= linkService.createLink(request);
      assertEquals(request.getOriginalUrl(), response.getOriginalUrl());
      assertNotNull(response.getShortCode());
      assertEquals(0, response.getClicks());
        verify(linkRepository).save(any(Link.class));
// Проверяем, что репозиторий вызвал сохранение объекта Link
    }
    @Test
    public void getLink() {
        Link link = new Link(1L, "abc12345", "https://youtube.com"
                , 5, LocalDateTime.now(), null);
        Mockito.when(linkRepository.findByShortCode("abc12345")).thenReturn(Optional.of(link));
       LinkResponse response = linkService.getLink("abc12345");
       assertEquals(link.getOriginalUrl(), response.getOriginalUrl());
       assertEquals(link.getClicks(), response.getClicks());
       assertEquals(link.getShortCode(), response.getShortCode());
    }
@Test
    public void getLinkNotFoundTest() {
        Mockito.when(linkRepository.findByShortCode("unknown")).thenReturn(Optional.empty());
        assertThrows(LinkNotFoundException.class,
                () -> linkService.getLink("unknown"));
}

}
