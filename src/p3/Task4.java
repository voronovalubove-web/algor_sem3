package p3;

import java.util.Scanner;

//алгоритм Кана
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        boolean[][] adj = new boolean[n][n];
        int[] inDegree = new int[n];

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            if (!adj[u][v]) {
                adj[u][v] = true;
                inDegree[v]++;
            }
        }

        int[] queue = new int[n];
        int head = 0, tail = 0;

        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue[tail++] = i;
            }
        }
        int initial = tail;

        while (head < tail) {
            int u = queue[head++];
            for (int v = 0; v < n; v++) {
                if (adj[u][v]) {
                    inDegree[v]--;
                    if (inDegree[v] == 0) {
                        queue[tail++] = v;
                    }
                }
            }
        }

        System.out.print("order=");
        for (int i = 0; i < tail; i++) {
            System.out.print(queue[i] + (i + 1 < tail ? " " : ""));
        }
        System.out.println(" initial=" + initial);
    }
}