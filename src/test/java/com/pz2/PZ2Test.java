package com.pz2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PZ2Test {

    @Test
    void testCalculateHorizonDistance() {
        // Высота 0 км
        assertEquals(0.0, PZ2.calculateHorizonDistance(0), 1e-10);
        
        // Высота 1 км
        double expected = Math.sqrt(Math.pow(6351, 2) - Math.pow(6350, 2));
        assertEquals(expected, PZ2.calculateHorizonDistance(1), 1e-10);
    }

    @Test
    void testSwapMinMax() {
        // Обычный случай
        int[] array1 = {3, 7, 2, 9, 1, 5};
        int[] result1 = PZ2.swapMinMax(array1);
        assertArrayEquals(new int[]{3, 7, 2, 1, 9, 5}, result1);
        
        // Все одинаковые элементы
        int[] array2 = {5, 5, 5};
        int[] result2 = PZ2.swapMinMax(array2);
        assertArrayEquals(new int[]{5, 5, 5}, result2);
        
        // Пустой массив
        int[] array3 = {};
        int[] result3 = PZ2.swapMinMax(array3);
        assertArrayEquals(new int[]{}, result3);
    }

    @Test
    void testIsRectangularArray() {
        // Прямоугольный массив
        int[][] rectangular = {{1, 2}, {3, 4}, {5, 6}};
        assertTrue(PZ2.isRectangularArray(rectangular));
        
        // Непрямоугольный массив
        int[][] nonRectangular = {{1, 2}, {3}, {4, 5, 6}};
        assertFalse(PZ2.isRectangularArray(nonRectangular));
        
        // Пустой массив
        int[][] empty = {};
        assertTrue(PZ2.isRectangularArray(empty));
    }

    @Test
    void testIsDivisibleBy4() {
        // Делится на 4
        assertTrue(PZ2.isDivisibleBy4(0));
        assertTrue(PZ2.isDivisibleBy4(4));
        assertTrue(PZ2.isDivisibleBy4(16));
        assertTrue(PZ2.isDivisibleBy4(100));
        
        // Не делится на 4
        assertFalse(PZ2.isDivisibleBy4(1));
        assertFalse(PZ2.isDivisibleBy4(2));
        assertFalse(PZ2.isDivisibleBy4(5));
        assertFalse(PZ2.isDivisibleBy4(99));
    }

    @Test
    void testDotProduct() {
        // Простые векторы
        double[] a = {1, 2, 3};
        double[] b = {4, 5, 6};
        assertEquals(32.0, PZ2.dotProduct(a, b), 1e-10);
        
        // Векторы из задания
        double[] vectorA = {1e19, 1023, 1e18, 1e15, 3, 1e-15};
        double[] vectorB = {1e21, 8, 1e-22, 1e13, 8011, 1e19};
        double expected = 1e40 + 8184 + 1e-4 + 1e28 + 24033 + 1e4;
        assertEquals(expected, PZ2.dotProduct(vectorA, vectorB), 1e20); // Большая погрешность из-за больших чисел
        
        // Исключения
        assertThrows(IllegalArgumentException.class, () -> PZ2.dotProduct(new double[]{1}, new double[]{1, 2}));
        assertThrows(IllegalArgumentException.class, () -> PZ2.dotProduct(null, new double[]{1}));
    }

    @Test
    void testSolveSystem() {
        // Простая система
        double[] solution = PZ2.solveSystem(2, 3, -5, 1, -2, 1);
        assertEquals(1.0, solution[0], 1e-10);
        assertEquals(1.0, solution[1], 1e-10);
        
        // Проверка решения подстановкой
        double x = solution[0];
        double y = solution[1];
        assertEquals(0, 2*x + 3*y - 5, 1e-10);
        assertEquals(0, x - 2*y + 1, 1e-10);
        
        // Вырожденная система
        assertThrows(IllegalArgumentException.class, () -> PZ2.solveSystem(1, 2, 3, 2, 4, 6));
    }
}