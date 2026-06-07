package org.example.spring_lab3_notifications.service;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

class SpyTest {

    @Test
    void shouldTestSpyOnList() {
        // Создаем реальный список
        List<String> realList = new ArrayList<>();

        // Оборачиваем его в шпиона
        // Метод сохраняет внутреннее поведение ArrayList, но начинает логировать вызовы.
        List<String> spyList = spy(realList);

        // Вызываем реальные методы у шпиона
        spyList.add("Spring");
        spyList.add("Boot");

        // Проверяем реальное состояние (шпион действительно выполнил логику добавления)
        assertEquals(2, spyList.size());
        assertEquals("Spring", spyList.get(0));

        // используем верифай, потому что шпион всё запомнил
        verify(spyList).add("Spring");
        verify(spyList).add("Boot");
    }
}