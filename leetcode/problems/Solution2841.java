package leetcode.problems;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
给你一个整数数组 nums 和两个正整数 m 和 k 。
请你返回 nums 中长度为 k 的 几乎唯一 子数组的 最大和 ，如果不存在几乎唯一子数组，请你返回 0 。
如果 nums 的一个子数组有至少 m 个互不相同的元素，我们称它是 几乎唯一 子数组。
子数组指的是一个数组中一段连续 非空 的元素序列。
 */
class Solution2841 {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(2);
        nums.add(6);
        nums.add(7);
        nums.add(3);
        nums.add(1);
        nums.add(7);

        new Solution2841().maxSum(nums, 3, 4);
    }

    public long maxSum(List<Integer> nums, int m, int k) {
        int l = nums.size();
        int[] arr = new int[l];
        for (int i = 0; i < l; i++) {
            arr[i] = nums.get(i);
        }

        long ans = 0;
        long s = 0;
        Map<Integer, Integer> cnt = new HashMap<>();

        for (int i = 0; i < l; i++) {
            s += arr[i];
            cnt.merge(arr[i], 1, Integer::sum);

            int left = i - k + 1;
            if (left < 0) {
                continue;
            }

            if (cnt.size() >= m) {
                ans = Math.max(ans, s);
            }

            int out = arr[left];
            s -= out;
            int c = cnt.get(out);
            if (c > 1) {
                cnt.put(out, c - 1);
            } else {
                cnt.remove(out);
            }

        }
        return ans;

    }
}

