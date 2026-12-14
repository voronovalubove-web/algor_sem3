package p3;

import java.util.Scanner;

// Алгоритм Краскала
public class Task3 {
    static int[] parent;

    static int find(int x) {
        while (parent[x] != x) {
            x = parent[x];
        }
        return x;
    }

    static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return false;
        }
        parent[rootB] = rootA;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        int[] u = new int[m];
        int[] v = new int[m];
        int[] w = new int[m];

        for (int i = 0; i < m; i++) {
            u[i] = sc.nextInt();
            v[i] = sc.nextInt();
            w[i] = sc.nextInt();
        }

        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < k; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            union(a, b);
        }

        for (int i = 0; i < m - 1; i++) {
            for (int j = 0; j < m - 1 - i; j++) {
                if (w[j] > w[j + 1]) {
                    int tempW = w[j];
                    w[j] = w[j + 1];
                    w[j + 1] = tempW;

                    int tempU = u[j];
                    u[j] = u[j + 1];
                    u[j + 1] = tempU;

                    int tempV = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = tempV;
                }
            }
        }

        int additionalCost = 0;
        for (int i = 0; i < m; i++) {
            if (union(u[i], v[i])) {
                additionalCost += w[i];
            }
        }

        System.out.println("additionalCost=" + additionalCost);
    }
}