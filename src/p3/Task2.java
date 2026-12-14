package p3;
import java.util.Scanner;

//алгоритм Дейкстры
public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int s = sc.nextInt();

        long inf = Long.MAX_VALUE / 2;
        long[][] graph = new long[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = (i == j) ? 0 : inf;
            }
        }

        boolean invalid = false;
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            long w = sc.nextLong();

            if (w < 0) {invalid = true;}
            else if (w < graph[u][v]) {graph[u][v] = w;}
        }

        if (invalid) {
            System.out.println("INVALID");
            return;
        }

        long[] dist = new long[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {dist[i] = graph[s][i];}

        for (int step = 0; step < n; step++) {
            int v = -1;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && (v == -1 || dist[i] < dist[v])) {
                    v = i;
                }
            }

            if (v == -1 || dist[v] == inf) {break;}

            visited[v] = true;

            for (int u = 0; u < n; u++) {
                if (graph[v][u] < inf && dist[v] + graph[v][u] < dist[u]) {
                    dist[u] = dist[v] + graph[v][u];
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(dist[i] == inf ? "INF" : dist[i]);
        }
        System.out.println();
    }
}