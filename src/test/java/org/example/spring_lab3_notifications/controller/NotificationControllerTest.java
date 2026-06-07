package org.example.spring_lab3_notifications.controller;

import org.example.spring_lab3_notifications.model.entity.Notification;
import org.example.spring_lab3_notifications.model.entity.User;
import org.example.spring_lab3_notifications.model.enums.NotificationChannel;
import org.example.spring_lab3_notifications.model.enums.NotificationStatus;
import org.example.spring_lab3_notifications.service.NotificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// @WebMvcTest указывает Spring Boot поднять ИСКЛЮЧИТЕЛЬНО веб-инфраструктуру для одного контроллера.
@WebMvcTest(controllers = NotificationController.class)
// Используем явную конфигурацию контекста, чтобы загрузить ТОЛЬКО контроллер и нашу локальную заглушку безопасности
@ContextConfiguration(classes = {NotificationController.class, NotificationControllerTest.TestSecurityConfig.class})
class NotificationControllerTest {

    // MockMvc — инструмент для выполнения имитационных HTTP-запросов к контроллеру напрямую.
    @Autowired
    private MockMvc mockMvc;

    // @MockBean создает мок-заглушку и кладет её прямо в контекст Spring приложения,
    // чтобы контроллер мог получить её через стандартный @Autowired/@RequiredArgsConstructor.
    @MockBean
    private NotificationService notificationService;

    // Внутренняя конфигурация безопасности, которая изолирует тест от реального SecurityConfig и JWT-фильтров
    @Configuration
    static class TestSecurityConfig {
        @Bean
        public SecurityFilterChain testSecurityFilterChain(HttpSecurity http) throws Exception {
            http
                    .csrf(AbstractHttpConfigurer::disable)
                    .authorizeHttpRequests(auth -> auth.anyRequest().permitAll()); // Разрешаем абсолютно любые запросы
            return http.build();
        }

        @MockBean
        private PasswordEncoder passwordEncoder;
    }

    @Test
    void shouldReturnAllNotifications() throws Exception {
        // Подготовка данных
        User user = new User();
        user.setId(1L);

        Notification notification = new Notification();
        notification.setId(1L);
        notification.setTitle("Тест");
        notification.setMessage("Сообщение");
        notification.setChannel(NotificationChannel.EMAIL);
        notification.setStatus(NotificationStatus.CREATED);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setRecipient(user);

        when(notificationService.getAllNotifications()).thenReturn(List.of(notification));

        // Выполнение и проверка
        mockMvc.perform(get("/notifications/all"))
                .andExpect(status().isOk());
    }
}