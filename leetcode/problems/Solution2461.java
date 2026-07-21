package leetcode.problems;


import java.util.*;

class Solution2461 {

    public static void main(String[] args) {
        int[] ints = {1, 5, 4, 2, 9, 9, 9};
        new Solution2461().maximumSubarraySum(ints, 3);
    }

    public long maximumSubarraySum(int[] nums, int k) {
        long ans = 0;
        long sum = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            // 1. 进入窗口
            sum += nums[i];
            map.merge(nums[i], 1, Integer::sum);

            int left = i - k + 1;
            if (left < 0) {
                continue;
            }

            // 2. 更新答案
            if (map.size() == k) {
                ans = Math.max(ans, sum);
            }

            // 3. 离开窗口
            int out = nums[left];
            sum -= out;
            int c = map.get(out);
            if (c > 1) {
                map.put(out, c - 1);
            } else {
                map.remove(out);
            }
        }

        return ans;
    }
}
