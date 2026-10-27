package leetcode.problems;

import java.util.Arrays;

/*
3963. 构造恰好一条路径的网格
给你两个整数 m 和 n，分别表示网格的行数和列数。
请你构造 任意 一个只包含字符 '.' 和 '#' 的 m x n 网格，其中：
 '.' 表示空单元格。
 '#' 表示障碍物单元格。
有效路径 是满足以下条件的空单元格序列：
 从左上角单元格 (0, 0) 开始。
 在右下角单元格 (m - 1, n - 1) 结束。
 只能向：
  右移动，从 (i, j) 到 (i, j + 1)，或者
  下移动，从 (i, j) 到 (i + 1, j)。
返回任意一个从左上角到右下角 恰好只有一条有效路径 的网格。
 */
class Solution3963 {
    public static void main(String[] args) {
        int m = 2, n = 3;
        new Solution3963().createGrid(m, n);
    }

    public String[] createGrid(int m, int n) {
        String[] ans = new String[m];
        ans[0] = ".".repeat(n);
        String row = "#".repeat(n - 1) + ".";
        for (int i = 1; i < m; i++) {
            ans[i] = row;
        }
        return ans;
    }

    public String[] createGrid1(int m, int n) {
        char[][] grid = new char[m][n];
        for (char[] chars : grid) {
            Arrays.fill(chars, '#');
        }
        int idx = n / 2;
        for (int i = 0; i < idx; i++) {
            grid[0][i] = '.';
        }
        for (int i = 0; i < m; i++) {
            grid[i][idx] = '.';
        }
        for (int i = idx; i < n; i++) {
            grid[m - 1][i] = '.';
        }
        String[] strings = new String[m];
        for (int i = 0; i < strings.length; i++) {
            strings[i] = new String(grid[i]);
        }
        return strings;
    }
}
