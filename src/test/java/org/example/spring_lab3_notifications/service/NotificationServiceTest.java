package org.example.spring_lab3_notifications.service;

import org.example.spring_lab3_notifications.model.dto.NotificationDto;
import org.example.spring_lab3_notifications.model.entity.Notification;
import org.example.spring_lab3_notifications.model.entity.User;
import org.example.spring_lab3_notifications.model.enums.NotificationChannel;
import org.example.spring_lab3_notifications.repository.NotificationRepository;
import org.example.spring_lab3_notifications.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    void shouldCreateNotification() {
        // Подготовка
        User user = new User();
        user.setId(1L);
        user.setEmail("ivan@example.com");

        NotificationDto dto = NotificationDto.builder()
                .title("Напоминание")
                .message("Завтра пара по Spring")
                .channel(NotificationChannel.EMAIL)
                .recipientId(1L)
                .build();

        Notification savedNotification = new Notification();
        savedNotification.setTitle(dto.getTitle());
        savedNotification.setMessage(dto.getMessage());
        savedNotification.setChannel(dto.getChannel());
        savedNotification.setRecipient(user);

        // Учим моки: сначала вернуть юзера, затем вернуть сохраненное уведомление
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(notificationRepository.save(any(Notification.class))).thenReturn(savedNotification);

        // Выполнение
        Notification result = notificationService.createNotification(dto);

        // Проверка
        assertNotNull(result);
        assertEquals("Напоминание", result.getTitle());
        assertEquals(NotificationChannel.EMAIL, result.getChannel());
        assertEquals(user, result.getRecipient());
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        NotificationDto dto = NotificationDto.builder()
                .title("Напоминание")
                .message("Сообщение")
                .channel(NotificationChannel.EMAIL)
                .recipientId(99L)
                .build();

        // Учим мок возвращать пустоту (пользователь не найден)
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        // Проверяем, что вызов метода бросит RuntimeException
        assertThrows(RuntimeException.class, () ->
                notificationService.createNotification(dto)
        );
    }

    // самзад3
    @Test
    void shouldGetNotificationById() {
        Long notificationId = 1L;
        Notification mockNotification = new Notification();
        mockNotification.setId(notificationId);
        mockNotification.setTitle("Тестовое уведомление");

        when(notificationRepository.findById(notificationId)).thenReturn(Optional.of(mockNotification));

        Notification result = notificationService.getNotificationById(notificationId);

        assertNotNull(result);
        assertEquals(notificationId, result.getId());
        assertEquals("Тестовое уведомление", result.getTitle());
        verify(notificationRepository).findById(notificationId); // Проверяем сам факт вызова
    }

    // самзад4
    @Test
    void shouldThrowExceptionWhenNotificationNotFound() {
        Long missingId = 99L;

        // Имитируем, что БД не нашла уведомление
        when(notificationRepository.findById(missingId)).thenReturn(Optional.empty());

        // Проверяем, что метод getNotificationById выбросит исключение
        assertThrows(RuntimeException.class, () ->
                notificationService.getNotificationById(missingId)
        );
    }
}