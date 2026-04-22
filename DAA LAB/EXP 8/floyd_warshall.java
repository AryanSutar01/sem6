public class floyd_warshall {
    static final int INF = 99999;

    // A utility function to print the solution
    static void printSolution(int dist[][], int V) {
        System.out.println("Following matrix shows the shortest distances between every pair of vertices");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + "   ");
            }
            System.out.println();
        }
    }

    // Implementation of Floyd-Warshall algorithm
    static void floydWarshall(int graph[][], int V) {
        int dist[][] = new int[V][V];

        // Initialize distance matrix same as input graph matrix
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                dist[i][j] = graph[i][j];

        // Add all vertices one by one to the set of intermediate vertices.
        // Before start of an iteration, we have shortest distances between all
        // pairs of vertices such that the shortest paths only include vertices
        // in set {0, 1, 2, .. k-1} as intermediate vertices.
        // After the iteration, vertex no. k is added to the set of intermediate vertices and
        // the set becomes {0, 1, 2, .. k}
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j])
                        dist[i][j] = dist[i][k] + dist[k][j];
                }
            }
        }

        printSolution(dist, V);
    }

    public static void main(String[] args) {
        int graph[][] = { {0,   5,  INF, 10},
                          {INF, 0,   3,  INF},
                          {INF, INF, 0,   1},
                          {6, INF, INF, 0} };
        int V = 4;

        floydWarshall(graph, V);
    }
}