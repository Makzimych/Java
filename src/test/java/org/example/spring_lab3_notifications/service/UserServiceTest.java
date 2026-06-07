package org.example.spring_lab3_notifications.service;

import org.example.spring_lab3_notifications.model.dto.UserDto;
import org.example.spring_lab3_notifications.model.entity.User;
import org.example.spring_lab3_notifications.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    // @Mock создает управляемый ложный объект-заглушку (мок) для интерфейса репозитория
    // Запросы в реальную базу данных выполняться не будут
    @Mock
    private UserRepository userRepository;

    // @InjectMocks реальный экземпляр тестируемого сервиса. Mockito автоматически
    // внедрит созданный выше мок 'userRepository' в конструктор этого сервиса.
    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUser() {
        // Подготовка данных
        UserDto dto = UserDto.builder()
                .name("Иван Иванов")
                .email("ivan@example.com")
                .phone("+79990001122")
                .deviceToken("device-token-123")
                .telegramChatId("123456789")
                .build();

        User savedUser = new User();
        savedUser.setName(dto.getName());
        savedUser.setEmail(dto.getEmail());
        savedUser.setPhone(dto.getPhone());
        savedUser.setDeviceToken(dto.getDeviceToken());
        savedUser.setTelegramChatId(dto.getTelegramChatId());

        // Программируем заглушку: когда репозиторий попросят сохранить любого User, возвращаем savedUser
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // Выполнение тестируемого метода
        User result = userService.createUser(dto);

        // Проверка
        assertNotNull(result);
        assertEquals("Иван Иванов", result.getName());
        assertEquals("ivan@example.com", result.getEmail());
    }

    @Test
    void shouldGetUserById() { // Самостоятельное задание 1
        // Подготовка
        Long targetId = 1L;
        User mockUser = new User();
        mockUser.setId(targetId);
        mockUser.setName("Тест Тестов");

        // Учим заглушку возвращать Optional с нашим пользователем
        when(userRepository.findById(targetId)).thenReturn(Optional.of(mockUser));

        // Выполнение
        User result = userService.getUserById(targetId);

        // Проверка
        assertNotNull(result);
        assertEquals(targetId, result.getId());
        assertEquals("Тест Тестов", result.getName());
        // Проверяем, что репозиторий дергали именно за этот ID
        verify(userRepository).findById(targetId);
    }

    @Test
    void shouldDeleteUser() { // Самостоятельноее задание 2
        // Подготовка
        Long targetId = 1L;
        User mockUser = new User();
        mockUser.setId(targetId);

        // deleteUser сначала ищет пользователя, поэтому нужно замокать findById
        when(userRepository.findById(targetId)).thenReturn(Optional.of(mockUser));

        // Выполнение (метод void, поэтому просто вызываем)
        userService.deleteUser(targetId);

        // Проверка
        // Проверяем, что findById был вызван для поиска
        verify(userRepository).findById(targetId);
        // !проверяем, что метод delete был вызван с найденным пользователем!
        verify(userRepository).delete(mockUser);
    }
}