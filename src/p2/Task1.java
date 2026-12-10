package p2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Task1 {

    /**
     * Корзинная сортировка.
     * Сортирует массив значений типа double из интервала [0, 1)
     * при условии примерно равномерного распределения.
     */
    public static void sort(double[] ratings) {
        if (ratings == null || ratings.length <= 1) {
            return;
        }

        int n = ratings.length;
        List<List<Double>> buckets = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        // Распределяем элементы по корзинам: индекс в диапазоне [0, n - 1]
        for (double rating : ratings) {
            int bucketIndex = (int) (rating * n);
            if (bucketIndex < 0) {
                bucketIndex = 0;
            } else if (bucketIndex >= n) {
                bucketIndex = n - 1;
            }
            buckets.get(bucketIndex).add(rating);
        }

        // Сортируем каждую корзину и собираем результат обратно в исходный массив
        int index = 0;
        for (List<Double> bucket : buckets) {
            Collections.sort(bucket);
            for (double value : bucket) {
                ratings[index++] = value;
            }
        }
    }

    public static void main(String[] args) {
        double[] test1 = {0.72, 0.18, 0.50, 0.03};
        sort(test1);
        System.out.println("Тест 1: " + Arrays.toString(test1));
        // Ожидается: [0.03, 0.18, 0.5, 0.72]

        double[] test2 = {0.66, 0.66, 0.10};
        sort(test2);
        System.out.println("Тест 2: " + Arrays.toString(test2));
        // Ожидается: [0.1, 0.66, 0.66]

        // Дополнительные проверки граничных случаев
        double[] empty = {};
        sort(empty);
        System.out.println("Пустой массив: " + Arrays.toString(empty));

        double[] single = {0.42};
        sort(single);
        System.out.println("Один элемент: " + Arrays.toString(single));

        double[] duplicates = {0.5, 0.5, 0.5, 0.5};
        sort(duplicates);
        System.out.println("Одинаковые значения: " + Arrays.toString(duplicates));
    }
}