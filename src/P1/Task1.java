package P1;

public class Task1 {
    public static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min]) min = j;
            }
            int tmp = a[i];
            a[i] = a[min];
            a[min] = tmp;
        }
    }

    public static void main(String[] args) {
        int[] testSizes = {10, 100, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000};

        for (int N : testSizes) {
            int[] arr = new int[N];
            for (int i = 0; i < N; i++) {
                arr[i] = N - i + 1;
            }

            long start = System.nanoTime();
            selectionSort(arr);
            long timeNs = System.nanoTime() - start;

            boolean isSorted = true;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    isSorted = false;
                    break;
                }
            }

            if (isSorted) {
                System.out.printf("N = %-6d | Время: %10d нс | Статус: OK%n", N, timeNs);
            } else {
                System.out.printf("N = %-6d | Статус: ОШИБКА! Массив не отсортирован.%n", N);
            }
        }
    }
}