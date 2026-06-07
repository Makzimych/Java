package org.example.spring_lab3_notifications.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    // Секретный ключ для подписи токенов. В реальном проекте он хранится в переменных окружения
    private final String secret = "verySecretKeyForJwtTokenVerySecretKey12345";

    // Получаем объект ключа из строки
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // Генерация токена
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username) // Кладем email пользователя
                .issuedAt(new Date()) // Время создания
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // Годен 24 часа
                .signWith(getSigningKey()) // Подписываем
                .compact(); // Собираем в строку
    }

    // Доп методы для самостоятельного задания №5

    // Извлечение имени пользователя (email) из токена
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Извлечение конкретного куска данных (claim) из токена
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Парсинг всего токена с автоматической проверкой срока действия
    private Claims extractAllClaims(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token) // Если токен просрочен, здесь будет выброшено ExpiredJwtException
                    .getPayload();
        } catch (io.jsonwebtoken.ExpiredJwtException e) {
            // Можно залогировать или выбросить собственное исключение
            throw new RuntimeException("Токен истек", e);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при парсинге токена", e);
        }
    }
}