package leetcode.problems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
2615. 等值距离和
给你一个下标从 0 开始的整数数组 nums。
现有一个长度等于 nums.length 的数组 arr 。对于满足 nums[j] == nums[i] 且 j != i 的所有 j ，arr[i] 等于所有 |i - j| 之和。
如果不存在这样的 j ，则令 arr[i] 等于 0 。返回数组 arr 。
 */
class Solution2615 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 1, 1, 2};
        new Solution2615().distance(nums);
    }

    public long[] distance(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            // 相同元素分到同一组，记录下标
            groups.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        long[] ans = new long[n];
        for (List<Integer> value : groups.values()) {
            int m = value.size();
            long s = 0;
            for (Integer x : value) {
                s += x - value.get(0);
                // value[0]到其他下标的距离之和
            }
            ans[value.getFirst()] = s;
            for (int i = 1; i < m; i++) {
                // 从计算value[i-1]到计算value[i]，考虑s增加了多少
                ans[value.get(i)] = s += (i * 2L - m) * (value.get(i) - value.get(i - 1));
            }
        }
        return ans;
    }

    public long[] distance1(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            // 相同元素分到同一组，记录下标
            groups.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        long[] ans = new long[n];
        long[] s = new long[n + 1];
        for (List<Integer> value : groups.values()) {
            int m = value.size();
            for (int i = 0; i < m; i++) {
                s[i + 1] = s[i] + value.get(i);
                // 前缀和
            }
            for (int i = 0; i < m; i++) {
                int target = value.get(i);
                long left = (long) target * i - s[i];
                // 蓝色面积
                long right = s[m] - s[i] - (long) target * (m - i);
                // 绿色面积
                ans[target] = left + right;
            }
        }
        return ans;
    }
}
