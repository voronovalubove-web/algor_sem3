package p3;
//нихуя тут не работает
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Task2 {

    private static class Edge {
        final int to;
        final long weight;

        Edge(int to, long weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    private static class Node {
        final int vertex;
        final long dist;

        Node(int vertex, long dist) {
            this.vertex = vertex;
            this.dist = dist;
        }
    }

    private static String nextToken(BufferedReader br, StringTokenizer[] stHolder) throws IOException {
        while (stHolder[0] == null || !stHolder[0].hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            stHolder[0] = new StringTokenizer(line);
        }
        return stHolder[0].nextToken();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer[] stHolder = new StringTokenizer[1];

        String tokN = nextToken(br, stHolder);
        if (tokN == null) {
            return;
        }
        String tokM = nextToken(br, stHolder);
        String tokS = nextToken(br, stHolder);
        if (tokM == null || tokS == null) {
            return;
        }

        int n = Integer.parseInt(tokN);
        int m = Integer.parseInt(tokM);
        int s = Integer.parseInt(tokS);

        List<List<Edge>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        boolean hasNegativeEdge = false;
        for (int i = 0; i < m; i++) {
            String tokU = nextToken(br, stHolder);
            String tokV = nextToken(br, stHolder);
            String tokW = nextToken(br, stHolder);
            if (tokU == null || tokV == null || tokW == null) {
                return;
            }
            int u = Integer.parseInt(tokU);
            int v = Integer.parseInt(tokV);
            long w = Long.parseLong(tokW);
            if (w < 0) {
                hasNegativeEdge = true;
            }
            adj.get(u).add(new Edge(v, w));
        }

        if (hasNegativeEdge) {
            System.out.println("INVALID");
            return;
        }

        final long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[n];
        Arrays.fill(dist, INF);
        dist[s] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingLong(node -> node.dist));
        pq.add(new Node(s, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            if (current.dist > dist[u]) {
                continue;
            }

            for (Edge edge : adj.get(u)) {
                long nextDist = dist[u] + edge.weight;
                if (nextDist < dist[edge.to]) {
                    dist[edge.to] = nextDist;
                    pq.add(new Node(edge.to, nextDist));
                }
            }
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(dist[i] == INF ? "INF" : dist[i]);
        }
        System.out.println(out);
    }
}