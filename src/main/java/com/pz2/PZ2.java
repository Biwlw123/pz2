package com.pz2;

public class PZ2 {

    // 1. Расстояние до горизонта
    public static double calculateHorizonDistance(double height) {
        final double EARTH_RADIUS = 6350.0; // км
        return Math.sqrt(Math.pow(EARTH_RADIUS + height, 2) - Math.pow(EARTH_RADIUS, 2));
    }

    // 2. Поменять местами максимальный и минимальный элемент
    public static int[] swapMinMax(int[] array) {
        if (array == null || array.length == 0) {
            return array;
        }

        int minIndex = 0;
        int maxIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[minIndex]) {
                minIndex = i;
            }
            if (array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }

        // Меняем местами
        int temp = array[minIndex];
        array[minIndex] = array[maxIndex];
        array[maxIndex] = temp;

        return array;
    }

    // 3. Проверка является ли массив прямоугольным
    public static boolean isRectangularArray(int[][] array) {
        if (array == null || array.length == 0) {
            return true;
        }

        int firstRowLength = array[0].length;
        for (int i = 1; i < array.length; i++) {
            if (array[i].length != firstRowLength) {
                return false;
            }
        }
        return true;
    }

    // 4. Проверка делимости на 4 без операции остатка
    public static boolean isDivisibleBy4(int number) {
        // Число делится на 4, если его последние две двоичные цифры равны 00
        return (number & 3) == 0;
    }

    // 5. Скалярное произведение векторов
    public static double dotProduct(double[] a, double[] b) {
        if (a == null || b == null || a.length != b.length) {
            throw new IllegalArgumentException("Векторы должны быть одинаковой длины и не null");
        }

        double result = 0.0;
        for (int i = 0; i < a.length; i++) {
            result += a[i] * b[i];
        }
        return result;
    }

    // 6. Решение системы уравнений
    public static double[] solveSystem(double a, double b, double c, double d, double e, double f) {
        double determinant = a * e - b * d;
        
        if (Math.abs(determinant) < 1e-10) {
            throw new IllegalArgumentException("Система не имеет единственного решения");
        }

        double x = (b * f - c * e) / determinant;
        double y = (c * d - a * f) / determinant;
        
        return new double[]{x, y};
    }
}