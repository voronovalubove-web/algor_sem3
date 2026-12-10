package P1;

public class Task2 {

    public static void mergeSort(int[] a) {
        if (a == null || a.length < 2) return;
        mergeSort(a, 0, a.length - 1);
    }

    private static void mergeSort(int[] a, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(a, left, mid);
        mergeSort(a, mid + 1, right);
        merge(a, left, mid, right);
    }

    private static void merge(int[] a, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = a[left + i];
        for (int i = 0; i < n2; i++) R[i] = a[mid + 1 + i];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) a[k++] = L[i++];
            else a[k++] = R[j++];
        }
        while (i < n1) a[k++] = L[i++];
        while (j < n2) a[k++] = R[j++];
    }

    public static void main(String[] args) {
        int[] testSizes = {128000, 64000, 32000, 16000, 8000, 4000, 2000, 1000, 100, 10};

        for (int N : testSizes) {
            int[] arr = new int[N];
            for (int i = 0; i < N; i++) {
                arr[i] = N - i + 1;
            }

            long start = System.nanoTime();
            mergeSort(arr);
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