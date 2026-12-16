package com.drvvdev.shortener.exception;

public class LinkExpiredException extends RuntimeException {
    public LinkExpiredException(String shortCode) {
        super("срок д-вия ссылки истек: " + shortCode);
        // Передаём сообщение об ошибке родительскому классу
    }
}
