package leetcode.problems;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
给你一个 m 行 n 列的二维网格 grid 和一个整数 k。你需要将 grid 迁移 k 次。
每次「迁移」操作将会引发下述活动：
位于 grid[i][j]（j < n - 1）的元素将会移动到 grid[i][j + 1]。
位于 grid[i][n - 1] 的元素将会移动到 grid[i + 1][0]。
位于 grid[m - 1][n - 1] 的元素将会移动到 grid[0][0]。
请你返回 k 次迁移操作后最终得到的 二维网格。
 */
class Solution1260 {
    public static void main(String[] args) {
        int[][] ints = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        new Solution1260().shiftGrid(ints, 1);

        // int[][] ints = {{1}, {2}, {3}, {4}, {7}, {6}, {5}};
        // new Solution1260().shiftGrid(ints, 23);

    }

    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int size = m * n;
        k %= size;
        reverse(grid, n, 0, size - 1);
        reverse(grid, n, 0, k - 1);
        reverse(grid, n, k, size - 1);

        List<List<Integer>> ans = new ArrayList<>(m);
        for (int[] row : grid) {
            List<Integer> list = new ArrayList<>(n);
            for (Integer x : row) {
                list.add(x);
            }
            ans.add(list);
        }
        return ans;
    }

    private void reverse(int[][] grid, int n, int l, int r) {
        while (l < r) {
            int x1 = l / n;
            int y1 = l % n;
            int x2 = r / n;
            int y2 = r % n;
            int temp = grid[x1][y1];
            grid[x1][y1] = grid[x2][y2];
            grid[x2][y2] = temp;
            l++;
            r--;
        }
    }

    public List<List<Integer>> shiftGrid2(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        List<List<Integer>> ans = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            ans.add(new ArrayList<>(Collections.nCopies(n, 0)));
        }
        int size = m * n;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int p = (i * n + j + k) % size;
                ans.get(p / n).set(p % n, grid[i][j]);
            }
        }
        return ans;
    }


    public List<List<Integer>> shiftGrid1(int[][] grid, int k) {
        int l1 = grid.length;
        int l2 = grid[0].length;
        k %= (l1 * l2);
        int[][] ans = new int[l1][l2];

        for (int y = 0; y < l1; y++) {
            for (int x = 0; x < l2; x++) {
                int newx = (x + k) % l2;
                int newy = (x + k) / l2 + y;
                if (newy >= l1) {
                    newy -= l1;
                }
                ans[newy][newx] = grid[y][x];
            }
        }

        List<List<Integer>> list1 = new ArrayList<>();
        for (int[] an : ans) {
            List<Integer> list2 = new ArrayList<>();
            for (int i : an) {
                list2.add(i);
            }
            list1.add(list2);
        }

        return list1;
    }
}
