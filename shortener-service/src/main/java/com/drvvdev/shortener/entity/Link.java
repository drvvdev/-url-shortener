package com.drvvdev.shortener.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Entity // Обозначает класс как сущность базы данных
@Table(name = "links") // Указывает название таблицы в PostgreSQL
@Getter // Автоматически создаёт геттеры
@Setter // Автоматически создаёт сеттеры
@NoArgsConstructor // Создаёт конструктор без параметров для JPA
@AllArgsConstructor // Создаёт конструктор со всеми полями
public class Link {
    @Id // Обозначает поле как первичный ключ таблицы
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PostgreSQL автоматически присваивает ID
    private Long id; // Уникальный идентификатор записи в БД
    private String shortCode; // Уникальный короткий код ссылки
    private String originalUrl; // Исходная длинная ссылка
    private int clicks; // Количество переходов по ссылке
    private LocalDateTime createdAt; // Дата и время создания ссылки
    private LocalDateTime expiresAt; // Дата и время истечения срока действия ссылки
}
