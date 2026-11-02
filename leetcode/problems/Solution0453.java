package leetcode.problems;

import java.util.Arrays;

/*
453. 最小操作次数使数组元素相等
给你一个长度为 n 的整数数组，每次操作将会使 n - 1 个元素增加 1 。返回让数组所有元素相等的最小操作次数。
 */
class Solution0453 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        new Solution0453().minMoves(nums);
    }

    public int minMoves(int[] nums) {
        long sum = 0;
        int min = Integer.MAX_VALUE;
        for (int num : nums) {
            sum += num;
            min = Math.min(min, num);
        }
        return (int) (sum - (long) min * nums.length);
    }

    public int minMoves1(int[] nums) {
        int minNum = Arrays.stream(nums).min().getAsInt();
        int res = 0;
        for (int num : nums) {
            res += num - minNum;
        }
        return res;
    }
}
