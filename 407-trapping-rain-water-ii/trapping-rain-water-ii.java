class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;

        if (m < 3 || n < 3) {
            return 0;
        }

        boolean[][] visited = new boolean[m][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0 || i == m - 1 || j == n - 1) {
                    pq.offer(new int[]{i, j, heightMap[i][j]});
                    visited[i][j] = true;
                }
            }
        }

        int water = 0;
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            for (int[] dir : directions) {
                int row = curr[0] + dir[0];
                int col = curr[1] + dir[1];

                if (row >= 0 && row < m && col >= 0 && col < n
                    && !visited[row][col]) {

                    visited[row][col] = true;

                    water += Math.max(0, curr[2] - heightMap[row][col]);

                    pq.offer(new int[]{
                        row, col, Math.max(curr[2], heightMap[row][col])
                    });
                }
            }
        }

        return water;
    }
}