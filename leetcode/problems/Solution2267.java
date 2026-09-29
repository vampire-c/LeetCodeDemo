package leetcode.problems;

/*
2267. 检查是否有合法括号字符串路径
一个括号字符串是一个 非空 且只包含 '(' 和 ')' 的字符串。如果下面 任意 条件为 真 ，那么这个括号字符串就是 合法的 。
字符串是 () 。
字符串可以表示为 AB（A 连接 B），A 和 B 都是合法括号序列。
字符串可以表示为 (A) ，其中 A 是合法括号序列。
给你一个 m x n 的括号网格图矩阵 grid 。网格图中一个 合法括号路径 是满足以下所有条件的一条路径：
路径开始于左上角格子 (0, 0) 。
路径结束于右下角格子 (m - 1, n - 1) 。
路径每次只会向 下 或者向 右 移动。
路径经过的格子组成的括号字符串是 合法 的。
如果网格图中存在一条 合法括号路径 ，请返回 true ，否则返回 false 。
 */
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
