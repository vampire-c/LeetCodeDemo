package leetcode.problems;

import java.util.HashMap;
import java.util.Map;

/*
4136. 使数组变为回文数组的最少操作次数
给你一个整数数组 nums。
你可以执行下述操作 任意 次（包括零次）：
  选择两个整数 x 和 y，将 nums 中所有值为 x 的元素替换为 y。
返回将 nums 变成 回文数组 所需的 最少操作次数。
如果一个数组从左到右和从右到左读取的结果相同，则称它为 回文数组。
 */
class Solution4136 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 3, 1, 4};
        new Solution4136().minOperations(nums);
    }

    private final Map<Integer, Integer> fa = new HashMap<>();

    public int minOperations(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length / 2; i++) {
            int x = find(nums[i]);
            int y = find(nums[nums.length - 1 - i]);
            if (x != y) {
                fa.put(x, y);
                ans++;
            }
        }
        return ans;
    }

    private int find(int x) {
        fa.putIfAbsent(x, x);
        if (fa.get(x) != x) {
            fa.put(x, find(fa.get(x)));
        }
        return fa.get(x);
    }
}
