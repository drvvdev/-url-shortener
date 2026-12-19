package com.drvvdev.shortener.repository;
import com.drvvdev.shortener.entity.Link;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface LinkRepository extends JpaRepository<Link, Long> {
    // Репозиторий для работы со ссылками в PostgreSQL
    Optional<Link> findByShortCode(String shortCode);
@Modifying
// Говорит Spring, что запрос изменяет данные в БД
@Transactional
// Обеспечивает выполнение операции в рамках транзакции
@Query("UPDATE Link l SET l.clicks = l.clicks + 1 WHERE l.shortCode = :shortCode")
// Здесь мы самостоятельно прописываем запрос к БД
 void incrementClicks(@Param("shortCode") String shortCode);
}

