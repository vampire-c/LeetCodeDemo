package leetcode.problems;

import java.util.List;

/*
给你一个长度为 n 的 质数 数组 nums 。你的任务是返回一个长度为 n 的数组 ans ，对于每个下标 i ，以下 条件 均成立：

ans[i] OR (ans[i] + 1) == nums[i]
除此以外，你需要 最小化 结果数组里每一个 ans[i] 。

如果没法找到符合 条件 的 ans[i] ，那么 ans[i] = -1 。

质数 指的是一个大于 1 的自然数，且它只有 1 和自己两个因数。
 */
class Solution3314 {

    public static void main(String[] args) {
        new Solution3314().minBitwiseArray(List.of(2, 3, 5, 7));
    }


    public int[] minBitwiseArray(List<Integer> nums) {
        int[] ans = new int[nums.size()];
        for (int i = 0; i < nums.size(); i++) {
            int temp = nums.get(i);
            if (temp == 2) {
                ans[i] = -1;
            } else {
                int lowbit = (temp + 1) & ~temp;
                ans[i] = temp ^ (lowbit >> 1);
            }
        }
        return ans;
    }

    public int[] minBitwiseArray2(List<Integer> nums) {
        int[] ans = new int[nums.size()];
        for (int i = 0; i < nums.size(); i++) {
            Integer temp = nums.get(i);
            if (temp == 2) {
                ans[i] = -1;
            } else {
                int t = ~temp;
                int lowbit = t & -t;
                ans[i] = temp ^ (lowbit >> 1);
            }
        }
        return ans;
    }

    public int[] minBitwiseArray1(List<Integer> nums) {
        int[] ints = new int[nums.size()];
        for (int i = 0; i < nums.size(); i++) {
            Integer target = nums.get(i);
            for (int temp = 0; temp < target; temp++) {
                if ((temp | (temp + 1)) == target) {
                    ints[i] = temp;
                    break;
                }
            }
        }
        for (int i = 0; i < ints.length; i++) {
            if (ints[i] == 0) {
                ints[i] = -1;
            }
        }
        return ints;
    }
}