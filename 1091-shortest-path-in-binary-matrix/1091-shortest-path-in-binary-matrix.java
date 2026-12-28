class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        // base case
        if (grid[0][0] == 1) {
            return -1;
        }

        int[][] dist = new int[n][m];
        for (int[] row : dist) {
            Arrays.fill(row, (int) 1e9);
        }

        // {distance, row, col}
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{1, 0, 0});
        dist[0][0] = 1;

        while (!q.isEmpty()) {
            int[] it = q.poll();
            int dis = it[0];
            int r = it[1];
            int c = it[2];

            if (r == n - 1 && c == m - 1) {
                return dis;
            }

            // 8 directions
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    int row = r + i;
                    int col = c + j;

                    if (row >= 0 && row < n && col >= 0 && col < m
                            && grid[row][col] == 0 && dis + 1 < dist[row][col]) {
                        dist[row][col] = dis + 1;
                        q.offer(new int[]{dis + 1, row, col});
                    }
                }
            }
        }

        return -1;
    }
}