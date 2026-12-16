package com.drvvdev.shortener.exception;

public class LinkNotFoundException extends RuntimeException {
    public LinkNotFoundException(String shortCode) {
        super("ссылка не найдена: " + shortCode);
        // Передаём сообщение об ошибке родительскому классу
    }
}
