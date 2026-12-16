package com.drvvdev.shortener.repository;
import com.drvvdev.shortener.entity.Link;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LinkRepository extends JpaRepository<Link, Long> {
    // Репозиторий для работы со ссылками в PostgreSQL
    Optional<Link> findByShortCode(String shortCode);
}

