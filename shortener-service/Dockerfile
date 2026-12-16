# Используем Java 17 для сборки проекта
FROM eclipse-temurin:17-jdk AS build

# Создаём рабочую директорию
WORKDIR /app

# Копируем файлы Maven
COPY .mvn .mvn
COPY mvnw pom.xml ./

# Разрешаем запуск Maven Wrapper в Linux
RUN chmod +x mvnw

# Копируем исходный код
COPY src src

# Собираем приложение
RUN ./mvnw clean package -DskipTests

# Используем Java 17 для запуска приложения
FROM eclipse-temurin:17-jre

WORKDIR /app

# Забираем собранный JAR-файл
COPY --from=build /app/target/*.jar app.jar

# Указываем порт приложения
EXPOSE 8080

# Запускаем приложение
ENTRYPOINT ["java", "-jar", "app.jar"]