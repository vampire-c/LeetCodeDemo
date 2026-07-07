package leetcode.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*
给你两个整数 n 和 m，以及两个整数数组 hBars 和 vBars。网格由 n + 2 条水平线和 m + 2 条竖直线组成，形成 1x1 的单元格。网格中的线条从 1 开始编号。

你可以从 hBars 中 删除 一些水平线条，并从 vBars 中删除一些竖直线条。注意，其他线条是固定的，无法删除。

返回一个整数表示移除一些线条（可以不移除任何线条）后，网格中 正方形空洞的最大面积 。
 */
class Solution2943 {

    public static void main(String[] args) {
        new Solution2943().maximizeSquareHoleArea(2, 3, new int[]{2, 3}, new int[]{2, 4});
        // new Solution2943().maximizeSquareHoleArea(2, 1, new int[]{2, 3}, new int[]{2});
    }

    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        int ans = Math.min(longestConsecutive(hBars), longestConsecutive(vBars)) + 1;
        return ans * ans;
    }

    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        Arrays.stream(nums).forEach(set::add);
        int ans = 0;
        for (Integer x : set) {
            if (set.contains(x - 1)) {
                continue;
            }
            int y = x + 1;
            while (set.contains(y)) {
                y++;
            }
            ans = Math.max(ans, y - x);
        }
        return ans;
    }

    public int longestConsecutive1(int[] nums) {
        Arrays.sort(nums);
        int ans = 1, count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                count++;
                ans = Math.max(ans, count);
            } else {
                count = 1;
            }
        }
        return ans;
    }
}