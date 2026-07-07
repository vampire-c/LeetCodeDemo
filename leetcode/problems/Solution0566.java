package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
在 MATLAB 中，有一个非常有用的函数 reshape ，它可以将一个 m x n 矩阵重塑为另一个大小不同（r x c）的新矩阵，但保留其原始数据。
给你一个由二维数组 mat 表示的 m x n 矩阵，以及两个正整数 r 和 c ，分别表示想要的重构的矩阵的行数和列数。
重构后的矩阵需要将原始矩阵的所有元素以相同的 行遍历顺序 填充。
如果具有给定参数的 reshape 操作是可行且合理的，则输出新的重塑矩阵；否则，输出原始矩阵。
 */
class Solution0566 {

    static void main(String[] args) {
        int[][] mat = {{1, 2}, {3, 4}};
        int[][] mat1 = {{1, 2, 3, 4, 5, 6}, {7, 8, 9, 10, 11, 12}};
        // new Solution0566().matrixReshape(mat, 1, 4);
        new Solution0566().matrixReshape(mat1, 3, 4);
    }

    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;
        if (m * n != r * c) {
            return mat;
        }
        int[][] ans = new int[r][c];
        for (int i = 0; i < m * n; i++) {
            int i1 = i / c;
            int i2 = i % c;
            int i3 = i / n;
            int i4 = i % n;
            ans[i / c][i % c] = mat[i / n][i % n];
        }
        return ans;
    }

    public int[][] matrixReshape1(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;
        if (m * n != r * c) {
            return mat;
        }
        List<Integer> list = new ArrayList<>();
        for (int[] ints : mat) {
            for (int anInt : ints) {
                list.add(anInt);
            }
        }
        int index = 0;
        int size = list.size();
        int[][] ans = new int[r][size / r];
        for (int i = 0; i < ans.length && index < size; i++) {
            for (int j = 0; j < ans[i].length && index < size; j++) {
                ans[i][j] = list.get(index++);
            }
        }
        return ans;
    }
}