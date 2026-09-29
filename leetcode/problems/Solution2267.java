package leetcode.problems;


class Solution2267 {
    public static void main(String[] args) {
        new Solution2267();
    }

    public boolean hasValidPath(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if ((m + n) % 2 == 0 || grid[0][0] == ')' || grid[m - 1][n - 1] == '(') {
            return false;
        }
        boolean[][][] vis = new boolean[m][n][(m + n + 1) / 2];
        return dfs(0, 0, 0, grid, vis); // 起点
    }

    private boolean dfs(int x, int y, int c, char[][] grid, boolean[][][] vis) {
        int m = grid.length;
        int n = grid[0].length;
        if (c > m - x + n - y - 1) {
            // 剪枝：即使后面都是 ')' 也不能把 c 减为 0
            return false;
        }
        if (x == m - 1 && y == n - 1) { // 终点
            return c == 1; // 上面提前判断了，终点一定是 ')'
        }
        if (vis[x][y][c]) {
            return false;
        }
        vis[x][y][c] = true;
        c += grid[x][y] == '(' ? 1 : -1;
        if (c < 0) { // 右括号比左括号还多
            return false;
        }
        return x < m - 1 && dfs(x + 1, y, c, grid, vis) || // 往下
                y < n - 1 && dfs(x, y + 1, c, grid, vis); // 往右
    }
}
