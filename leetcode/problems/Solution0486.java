package leetcode.problems;

import java.util.Arrays;

/*
给你一个整数数组 nums。
玩家 1 和玩家 2 基于这个数组设计了一个游戏。
玩家 1 和玩家 2 轮流进行自己的回合，玩家 1 先手。开始时，两个玩家的初始分值都是 0 。
每一回合，玩家从数组的 任意一端 取一个数字（即，nums[0] 或 nums[nums.length - 1]），取到的数字将会从数组中 移除（数组长度减 1 ）。
玩家选中的数字将会加到他的得分上。当数组中没有剩余数字可取时，游戏结束。
如果玩家 1 能成为赢家，返回 true 。
注意，如果两个玩家得分相等，同样认为玩家 1 是游戏的赢家。你可以假设每个玩家的玩法都会使他的分数最大化。
 */
class Solution0486 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 5, 2};
        new Solution0486().predictTheWinner(nums);
    }

    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        int[] f = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            f[i] = nums[i];
            for (int j = i + 1; j < n; j++) {
                f[j] = Math.max(nums[i] - f[j], nums[j] - f[j - 1]);
            }
        }
        return f[n - 1] >= 0;
    }

    public boolean predictTheWinner2(int[] nums) {
        int n = nums.length;
        int[][] f = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            f[i][i] = nums[i];
            for (int j = i + 1; j < n; j++) {
                f[i][j] = Math.max(nums[i] - f[i + 1][j], nums[j] - f[i][j - 1]);
            }
        }
        return f[0][n - 1] >= 0;
    }

    public boolean predictTheWinner1(int[] nums) {
        int n = nums.length;
        int[][] memo = new int[n][n];
        for (int[] row : memo) {
            Arrays.fill(row, Integer.MIN_VALUE);
            // MIN_VALUE表示该状态没有计算过
        }
        return dfs(0, n - 1, nums, memo) >= 0;
    }

    private int dfs(int i, int j, int[] nums, int[][] memo) {
        if (memo[i][j] != Integer.MIN_VALUE) { // 之前计算过
            return memo[i][j];
        }
        if (i == j) {
            return memo[i][j] = nums[i]; // 记忆化
        }
        return memo[i][j] = Math.max(nums[i] - dfs(i + 1, j, nums, memo),
                nums[j] - dfs(i, j - 1, nums, memo));
    }

}
