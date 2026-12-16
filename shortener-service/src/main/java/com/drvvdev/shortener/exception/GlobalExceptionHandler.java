package com.drvvdev.shortener.exception;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.util.Map;
@RestControllerAdvice // Перехватывает ошибки и формирует ответ клиенту
public class GlobalExceptionHandler {
    @ExceptionHandler(LinkNotFoundException.class)
// Срабатывает при возникновении этого исключения
    public ResponseEntity<Map<String, String>> handleNotFound(LinkNotFoundException exception) {
        Map<String, String> response = Map.of("error", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    @ExceptionHandler(LinkExpiredException.class)
    public ResponseEntity<Map<String, String>> handleExpired(LinkExpiredException exception) {
        Map<String, String> response = Map.of("error", exception.getMessage());
        return ResponseEntity.status(HttpStatus.GONE).body(response);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation (MethodArgumentNotValidException exception) {
        Map<String, String> response = Map.of("error", "Некорректный URL или данные запроса");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
