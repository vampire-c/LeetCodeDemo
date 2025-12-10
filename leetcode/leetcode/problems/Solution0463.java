package leetcode.problems;

class Solution0463 {

    static void main(String[] args) {
        new Solution0463().islandPerimeter(new int[][]{{0, 1, 0, 0}, {1, 1, 1, 0}, {0, 1, 0, 0}, {1, 1, 0, 0}});
    }

    public int islandPerimeter(int[][] grid) {
        int ans = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1) {
                    ans += get(grid, i, j);
                }
            }
        }
        return ans;
    }

    private int get(int[][] grid, int i, int j) {
        int ans = 0;
        ans += (i == 0 || grid[i - 1][j] == 0) ? 1 : 0;
        ans += (i == grid.length - 1 || grid[i + 1][j] == 0) ? 1 : 0;
        ans += (j == 0 || grid[i][j - 1] == 0) ? 1 : 0;
        ans += (j == grid[i].length - 1 || grid[i][j + 1] == 0) ? 1 : 0;
        return ans;
    }
}