package p3;
//тут тоже нихуя не работает
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class Task1 {

    private static class FastScanner {
        private final InputStream in = new BufferedInputStream(System.in);
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) {
                    return -1;
                }
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            while ((c = readByte()) <= ' ') {
                if (c == -1) {
                    return Integer.MIN_VALUE;
                }
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner();
        int n = scanner.nextInt();
        if (n == Integer.MIN_VALUE) {
            return;
        }
        int m = scanner.nextInt();

        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }

        int k = scanner.nextInt();
        int[] starts = new int[k];
        for (int i = 0; i < k; i++) {
            starts[i] = scanner.nextInt();
        }

        StringBuilder out = new StringBuilder();
        int[] queue = new int[n];
        boolean[] visited = new boolean[n];

        for (int s = 0; s < k; s++) {
            int start = starts[s];

            for (int i = 0; i < n; i++) {
                visited[i] = false;
            }

            int head = 0;
            int tail = 0;

            visited[start] = true;
            queue[tail++] = start;

            while (head < tail) {
                int curr = queue[head++];
                List<Integer> neighbors = adj[curr];
                for (int i = 0; i < neighbors.size(); i++) {
                    int nxt = neighbors.get(i);
                    if (!visited[nxt]) {
                        visited[nxt] = true;
                        queue[tail++] = nxt;
                    }
                }
            }

            boolean first = true;
            for (int v = 0; v < n; v++) {
                if (visited[v]) {
                    if (!first) {
                        out.append(' ');
                    }
                    out.append(v);
                    first = false;
                }
            }
            out.append('\n');
        }

        System.out.print(out);
    }
}