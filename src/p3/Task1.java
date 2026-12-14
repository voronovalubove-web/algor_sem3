package p3;
import java.util.Scanner;

//dfs
public class Task1 {
    static int[] head;
    static int[] to;
    static int[] next;
    static int edgeCount = 0;

    static void addEdge(int u, int v) {
        to[edgeCount] = v;
        next[edgeCount] = head[u];
        head[u] = edgeCount++;
    }

    // Классический рекурсивный DFS
    static void dfs(int v, boolean[] visited) {
        visited[v] = true;

        for (int e = head[v]; e != -1; e = next[e]) {
            int u = to[e];
            if (!visited[u]) {
                dfs(u, visited);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        head = new int[n];
        for (int i = 0; i < n; i++) {
            head[i] = -1;
        }

        to = new int[2 * m];
        next = new int[2 * m];

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            addEdge(u, v);
            addEdge(v, u);
        }

        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            int start = sc.nextInt();
            boolean[] visited = new boolean[n];

            dfs(start, visited);

            // Выводим отмеченные вершины по возрастанию их номеров
            boolean first = true;
            for (int v = 0; v < n; v++) {
                if (visited[v]) {
                    if (!first) {
                        System.out.print(" ");
                    }
                    System.out.print(v);
                    first = false;
                }
            }
            System.out.println();
        }
    }
}