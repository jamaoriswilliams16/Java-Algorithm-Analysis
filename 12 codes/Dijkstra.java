public class Dijkstra {

    public static void main(String[] args) {

        int[][] graph = {
                {0,4,0,0},
                {4,0,8,0},
                {0,8,0,7},
                {0,0,7,0}
        };

        int[] dist = {
                Integer.MAX_VALUE,
                Integer.MAX_VALUE,
                Integer.MAX_VALUE,
                Integer.MAX_VALUE
        };

        boolean[] visited =
                new boolean[4];

        dist[0] = 0;

        for (int i = 0; i < 4; i++) {

            int u = -1;

            for (int j = 0; j < 4; j++) {

                if (!visited[j] &&
                        (u == -1 ||
                                dist[j] < dist[u]))

                    u = j;
            }

            visited[u] = true;

            for (int v = 0; v < 4; v++) {

                if (graph[u][v] > 0)

                    dist[v] = Math.min(
                            dist[v],
                            dist[u] + graph[u][v]);
            }
        }

        for (int d : dist)
            System.out.println(d);
    }
}