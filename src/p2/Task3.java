package p2;

import java.util.Arrays;

public class Task3 {
    private static final int LEVELS_COUNT = 4; // Допустимые уровни доступа: 0, 1, 2, 3

    /**
     * Устойчивая сортировка подсчётом массива уровней доступа (0..3).
     */
    public static void sort(int[] levels) {
        if (levels == null || levels.length <= 1) {
            return;
        }

        int n = levels.length;
        int[] count = new int[LEVELS_COUNT];
        int[] output = new int[n];

        // 1. Подсчёт количества элементов каждого уровня доступа
        for (int level : levels) {
            validateLevel(level);
            count[level]++;
        }

        // 2. Префиксные суммы: конечные позиции (1-based) для каждого уровня
        for (int i = 1; i < LEVELS_COUNT; i++) {
            count[i] += count[i - 1];
        }

        // 3. Запись справа налево для сохранения исходного порядка внутри групп
        for (int i = n - 1; i >= 0; i--) {
            int level = levels[i];
            output[--count[level]] = level;
        }

        System.arraycopy(output, 0, levels, 0, n);
    }

    private static void validateLevel(int level) {
        if (level < 0 || level >= LEVELS_COUNT) {
            throw new IllegalArgumentException("Недопустимый уровень доступа: " + level);
        }
    }

    public static void main(String[] args) {
        int[] test1 = {3, 0, 2, 3, 1};
        sort(test1);
        System.out.println("Тест 1: " + Arrays.toString(test1));
        // Ожидается: [0, 1, 2, 3, 3]

        int[] test2 = {2, 2, 0, 3};
        sort(test2);
        System.out.println("Тест 2: " + Arrays.toString(test2));
        // Ожидается: [0, 2, 2, 3]

        // Дополнительные проверки граничных случаев
        int[] single = {1};
        sort(single);
        System.out.println("Один элемент: " + Arrays.toString(single));
        // Ожидается: [1]

        int[] empty = {};
        sort(empty);
        System.out.println("Пустой массив: " + Arrays.toString(empty));
        // Ожидается: []
    }
}