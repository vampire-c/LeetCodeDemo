package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
3289. 数字小镇中的捣蛋鬼
数字小镇 Digitville 中，存在一个数字列表 nums，其中包含从 0 到 n - 1 的整数。
每个数字本应 只出现一次，然而，有 两个 顽皮的数字额外多出现了一次，使得列表变得比正常情况下更长。
为了恢复 Digitville 的和平，作为小镇中的名侦探，请你找出这两个顽皮的数字。
返回一个长度为 2 的数组，包含这两个数字（顺序任意）。
 */
class Solution3289 {
    public static void main(String[] args) {
        int[] nums = new int[]{0, 1, 1, 0};
        new Solution3289().getSneakyNumbers(nums);
    }

    public int[] getSneakyNumbers(int[] nums) {
        int n = nums.length - 2;
        int a = -n * (n - 1) / 2;
        int b = -n * (n - 1) * (n * 2 - 1) / 6;
        for (int x : nums) {
            a += x;
            b += x * x;
        }
        int x = (a - (int) Math.sqrt(b * 2 - a * a)) / 2;
        return new int[]{x, a - x};
    }

    public int[] getSneakyNumbers2(int[] nums) {
        int n = nums.length - 2;
        int xorAll = n ^ (n + 1); // n 和 n+1 多异或
        for (int i = 0; i < nums.length; i++) {
            xorAll ^= i ^ nums[i];
        }
        int shift = Integer.numberOfTrailingZeros(xorAll);

        int[] ans = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (i < n) {
                ans[i >> shift & 1] ^= i;
            }
            ans[nums[i] >> shift & 1] ^= nums[i];
        }
        return ans;
    }

    public int[] getSneakyNumbers1(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int[] res = new int[2];
        int idx = 0;
        for (int num : nums) {
            if (!set.add(num)) {
                res[idx++] = num;
            }
        }
        return res;
    }
}
