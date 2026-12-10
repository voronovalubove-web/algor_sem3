package p2;

import java.util.Arrays;

public class Task2 {

    private static final int RADIX = 10;
    private static final int DIGITS_COUNT = 6;

    /**
     * Устойчивая LSD-поразрядная сортировка массива 6-значных табельных номеров.
     */
    public static void sort(int[] ids) {
        if (ids == null || ids.length <= 1) {
            return;
        }

        int n = ids.length;
        int[] buffer = new int[n];
        int divisor = 1;

        for (int step = 0; step < DIGITS_COUNT; step++) {
            int[] count = new int[RADIX];

            // 1. Подсчёт частот цифр текущего разряда
            for (int id : ids) {
                int digit = (id / divisor) % RADIX;
                count[digit]++;
            }

            // 2. Префиксные суммы для определения позиций в буфере
            for (int i = 1; i < RADIX; i++) {
                count[i] += count[i - 1];
            }

            // 3. Сборка справа налево сохраняет порядок равных элементов
            for (int i = n - 1; i >= 0; i--) {
                int digit = (ids[i] / divisor) % RADIX;
                buffer[--count[digit]] = ids[i];
            }

            System.arraycopy(buffer, 0, ids, 0, n);
            divisor *= RADIX;
        }
    }

    public static void main(String[] args) {
        // Тест 1 из условия
        int[] test1 = {120045, 120003, 999999};
        sort(test1);
        System.out.println("Тест 1: " + Arrays.toString(test1));
        // Ожидается: [120003, 120045, 999999]

        // Тест 2 из условия
        int[] test2 = {7, 100000, 7};
        sort(test2);
        System.out.println("Тест 2: " + Arrays.toString(test2));
        // Ожидается: [7, 7, 100000]

        // Граничные значения 6-значного диапазона (000000..999999)
        int[] bounds = {999999, 0, 500000, 1, 999998};
        sort(bounds);
        System.out.println("Границы: " + Arrays.toString(bounds));
        // Ожидается: [0, 1, 500000, 999998, 999999]

        // Повторяющиеся значения и уже отсортированный массив
        int[] duplicates = {123456, 123456, 123456};
        sort(duplicates);
        System.out.println("Дубликаты: " + Arrays.toString(duplicates));
        // Ожидается: [123456, 123456, 123456]

        // Массив из одного элемента и пустой массив
        int[] single = {42};
        sort(single);
        System.out.println("Один элемент: " + Arrays.toString(single));
        // Ожидается: [42]

        int[] empty = {};
        sort(empty);
        System.out.println("Пустой массив: " + Arrays.toString(empty));
        // Ожидается: []
    }
}