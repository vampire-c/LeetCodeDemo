package leetcode.problems;

/*
给你一个下标从 0 开始且大小为 m x n 的整数矩阵 mat 和一个整数 k 。矩阵行的下标是从 0 开始的。
进行下面操作 k 次：
偶数行（0, 2, 4, ...）循环向左移动。
奇数行（1, 3, 5, ...）循环向右移动。
如果经过 k 步后的最终修改矩阵与原始矩阵相同，则返回 true，否则返回 false。
 */
class Solution2946 {
    public static void main(String[] args) {
        // int[][] ints = new int[][]{{1, 2, 3, 4, 5, 6}, {7, 8, 9, 10, 11, 12}, {13, 14, 15, 16, 17, 18}};
        int[][] ints = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        new Solution2946().areSimilar(ints, 3);
    }

    public boolean areSimilar(int[][] mat, int k) {
        int n = mat[0].length;
        for (int[] row : mat) {
            for (int i = 0; i < n; i++) {
                if (row[i] != row[(i + k) % n]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean areSimilar1(int[][] mat, int k) {
        int[][] matClone = mat.clone();
        int l = matClone.length;
        int r = matClone[0].length;
        k = k % r;
        for (int i = 0; i < l; i++) {
            if (i % 2 == 0) {
                matClone[i] = test(mat[i], -k);
            } else {
                matClone[i] = test(mat[i], +k);
            }
        }

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < r; j++) {
                if (matClone[i][j] != mat[i][j]) {
                    return false;
                }
            }
        }

        return true;
    }

    public int[] test(int[] mat, int k) {
        int[] res = new int[mat.length];
        for (int i = 0; i < mat.length; i++) {
            int j = i + k;
            if (j < 0) {
                j += mat.length;
            } else if (j >= mat.length) {
                j = j - mat.length;
            }
            res[j] = mat[i];
        }
        return res;
    }

}
