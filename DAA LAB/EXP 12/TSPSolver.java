import java.util.Arrays;

public class TSPSolver {
    private final int N;
    private final int[][] distance;
    private final int[][] memo;
    private final int VISITED_ALL;

    public TSPSolver(int[][] distance) {
        this.N = distance.length;
        this.distance = distance;
        this.VISITED_ALL = (1 << N) - 1;
        this.memo = new int[1 << N][N];
        for (int[] row : memo) Arrays.fill(row, -1);
    }

    public int solve(int mask, int pos) {
        if (mask == VISITED_ALL) {
            return distance[pos][0]; // Return to starting city
        }
        if (memo[mask][pos] != -1) return memo[mask][pos];

        int ans = Integer.MAX_VALUE;
        for (int city = 0; city < N; city++) {
            if ((mask & (1 << city)) == 0) { // If city is unvisited
                int newDist = distance[pos][city] + solve(mask | (1 << city), city);
                ans = Math.min(ans, newDist);
            }
        }
        return memo[mask][pos] = ans;
    }

    public static void main(String[] args) {
        int[][] distMatrix = {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
        };
        TSPSolver solver = new TSPSolver(distMatrix);
        System.out.println("Minimum Cost: " + solver.solve(1, 0));
    }
}
