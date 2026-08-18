package leetcode.problems;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
给你一个整数数组 nums 和一个整数 k 。
如果整数 x 恰好仅出现在 nums 中的一个大小为 k 的子数组中，则认为 x 是 nums 中的几近缺失（almost missing）整数。
返回 nums 中 最大的几近缺失 整数，如果不存在这样的整数，返回 -1 。
子数组 是数组中的一个连续元素序列。
 */
class Solution3471 {
    public static void main(String[] args) {
        int[] ints = new int[]{3, 9, 2, 1, 7};
        new Solution3471().largestInteger(ints, 3);
    }

    public int largestInteger(int[] nums, int k) {
        int l = nums.length;
        if (k == l) {
            return Arrays.stream(nums).max().getAsInt();
        }
        if (k == 1) {
            Map<Integer, Integer> cnt = new HashMap<>();
            for (int num : nums) {
                cnt.merge(num, 1, Integer::sum);
            }
            int ans = -1;
            for (Map.Entry<Integer, Integer> entry : cnt.entrySet()) {
                if (entry.getValue() == 1) {
                    ans = Math.max(ans, entry.getKey());
                }
            }
            return ans;
        }
        // nums[0] 不能出现在其他地方，nums[l-1]同理
        return Math.max(f(nums, 1, l, nums[0]), f(nums, 0, l - 1, nums[l - 1]));
    }

    private int f(int[] nums, int begin, int end, int x) {
        for (int i = begin; i < end; i++) {
            if (nums[i] == x) {
                return -1;
            }
        }
        return x;
    }

}
