class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = count(grid);
        int[][] reversed = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i];
        }
        total += count(reversed);
        return total;
    }

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] next = new int[n];
        int total = 0;

        for (int i = m - 1; i >= 0; i--) {
            int[] cur = new int[n];
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int left = j > 0 ? next[j - 1] : 0;
                    int mid = next[j];
                    int right = j + 1 < n ? next[j + 1] : 0;
                    cur[j] = 1 + Math.min(left, Math.min(mid, right));
                    total += cur[j] - 1;
                }
            }
            next = cur;
        }

        return total;
    }
}