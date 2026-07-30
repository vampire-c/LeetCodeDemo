package leetcode.problems;

/*
给你一个 m x n 的整数矩阵 grid，以及三个整数 x、y 和 k。
整数 x 和 y 表示一个 正方形子矩阵 的左上角下标，整数 k 表示该正方形子矩阵的边长。
你的任务是垂直翻转子矩阵的行顺序。
返回更新后的矩阵。
 */
class Solution3643 {
    public static void main(String[] args) {
        new Solution3643().reverseSubmatrix(
                new int[][]{
                        {1, 2, 3, 4, 5, 6},
                        {7, 8, 9, 10, 11, 12},
                        {13, 14, 15, 16, 17, 18},
                        {19, 20, 21, 22, 23, 24},
                        {25, 26, 27, 28, 29, 30},
                        {31, 32, 33, 34, 35, 36}
                },
                1,
                1,
                4);
    }

    public int[][] reverseSubmatrix(int[][] grid, int x, int y, int k) {
        int left = x;
        int right = x + k - 1;
        while (left < right) {
            int j = y;
            while (j < y + k) {
                int tmp = grid[left][j];
                grid[left][j] = grid[right][j];
                grid[right][j] = tmp;
                j++;
            }
            left++;
            right--;
        }
        return grid;
    }
}
