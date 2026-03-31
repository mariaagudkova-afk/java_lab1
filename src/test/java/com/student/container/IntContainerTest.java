package com.student.container;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для класса IntContainer.
 */
public class IntContainerTest {

    @Test
    public void testAddAndGet() {
        IntContainer container = new IntContainer();
        container.add(5);
        container.add(10);
        container.add(15);

        assertEquals(3, container.size());
        assertEquals(5, container.get(0));
        assertEquals(10, container.get(1));
        assertEquals(15, container.get(2));
    }

    @Test
    public void testRemove() {
        IntContainer container = new IntContainer();
        container.add(1);
        container.add(2);
        container.add(3);

        container.remove(1); // Удаляем элемент с индексом 1 (значение 2)

        assertEquals(2, container.size());
        assertEquals(1, container.get(0));
        assertEquals(3, container.get(1));
    }

    @Test
    public void testGetOutOfBounds() {
        IntContainer container = new IntContainer();
        container.add(1);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            container.get(5);
        });
    }

    @Test
    public void testRemoveOutOfBounds() {
        IntContainer container = new IntContainer();
        container.add(1);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            container.remove(5);
        });
    }

    @Test
    public void testResize() {
        IntContainer container = new IntContainer();

        // Добавляем больше 10 элементов (начальная ёмкость)
        for (int i = 0; i < 20; i++) {
            container.add(i);
        }

        assertEquals(20, container.size());
        assertEquals(0, container.get(0));
        assertEquals(19, container.get(19));
    }

    @Test
    public void testEmptyContainer() {
        IntContainer container = new IntContainer();
        assertEquals(0, container.size());
    }
}