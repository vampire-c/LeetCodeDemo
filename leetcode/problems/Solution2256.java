package leetcode.problems;

/*
2256. 最小平均差
给你一个下标从 0 开始长度为 n 的整数数组 nums 。
下标 i 处的 平均差 指的是 nums 中 前 i + 1 个元素平均值和 后 n - i - 1 个元素平均值的 绝对差 。两个平均值都需要 向下取整 到最近的整数。
请你返回产生 最小平均差 的下标。如果有多个下标最小平均差相等，请你返回 最小 的一个下标。
注意：
  两个数的 绝对差 是两者差的绝对值。
   n 个元素的平均值是 n 个元素之 和 除以（整数除法） n 。
   0 个元素的平均值视为 0 。
 */
class Solution2256 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 5, 3, 9, 5, 3};
        new Solution2256().minimumAverageDifference(nums);
    }

    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) {
            total += x;
        }

        long minDiff = total / n;
        int ans = n - 1;
        long s = 0;
        for (int i = n - 1; i > 0; i--) {
            s += nums[i];
            long diff = Math.abs((total - s) / i - s / (n - i));
            if (diff <= minDiff) {
                minDiff = diff;
                ans = i - 1;
            }
        }

        return ans;
    }
    public int minimumAverageDifference1(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) {
            total += x;
        }

        long s = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n - 1; i++) {
            s += nums[i];
            long diff = Math.abs(s / (i + 1) - (total - s) / (n - 1 - i));
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        // 特殊处理 i = n-1 的情况
        long diff = total / n;
        if (diff < minDiff) {
            ans = n - 1;
        }

        return ans;
    }
}
