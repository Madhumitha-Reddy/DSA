class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        int max = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                max = Math.max(max, dfs(matrix, dp, i, j));
            }
        }

        return max;
    }

    private int dfs(int[][] matrix, int[][] dp, int i, int j) {
        if (dp[i][j] != 0) {
            return dp[i][j];
        }

        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int max = 1;

        for (int[] dir : directions) {
            int r = i + dir[0];
            int c = j + dir[1];

            if (r >= 0 && r < matrix.length &&
                c >= 0 && c < matrix[0].length &&
                matrix[r][c] > matrix[i][j]) {

                max = Math.max(max, 1 + dfs(matrix, dp, r, c));
            }
        }

        return dp[i][j] = max;
    }
}