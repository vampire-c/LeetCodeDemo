package leetcode.problems;

/*
4149. 子数组极值比之和 III
给你一个整数数组 nums。
对于一个 子数组，记：
  mn 为该子数组的 最小值。
  mx 为该子数组的 最大值。
子数组的 极值比 定义为 mn / mx，其中除法结果 向下取整。例如，2 / 5 = 0，4 / 4 = 1。
返回 nums 的所有子数组的 极值比 之和。
子数组 是数组中一段连续且非空的元素序列。
 */
class Solution4149 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 2, 5};
        new Solution4149().extremumRatioSum(nums);
    }

    public long extremumRatioSum(int[] nums) {
        long ans = 0;
        int cnt = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i == 0 || nums[i] != nums[i - 1]) {
                cnt = 1;
            } else {
                cnt++;
            }
            ans += cnt;
        }
        return ans;
    }

}
