package org.example.spring_lab3_notifications;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleTest {

    @BeforeEach
    void setup() {
        System.out.println("Подготовка перед тестом...");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Очистка после теста...\n");
    }

    @Test
    void shouldAddNumbers() {
        System.out.println("Выполнение shouldAddNumbers");
        int result = 2 + 3;
        assertEquals(5, result);
    }

    @Test
    void shouldCheckAssertions() {
        System.out.println("Выполнение shouldCheckAssertions");
        String value = "Spring";

        assertEquals("Spring", value);
        assertNotNull(value);
        assertTrue(value.startsWith("Sp"));
        assertFalse(value.isEmpty());
    }

    @Test
    void shouldThrowException() {
        System.out.println("Выполнение shouldThrowException");
        assertThrows(ArithmeticException.class, () -> {
            int result = 10 / 0;
        });
    }
}