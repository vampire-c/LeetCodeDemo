package leetcode.problems;

/*
4121. 使数组中所有元素相等的最小成本
给你一个长度为 n 的整数数组 nums。
你可以从以下操作中 任意 选择，执行 任意 次，顺序 任意。
  前缀操作：选择一个满足 0 < i < n - 1 的下标 i，将下标从 0 到 i - 1 的 所有 元素设为 nums[i]。该操作的成本为 i * nums[i]。
  后缀操作：选择一个满足 0 < i < n - 1 的下标 i，将下标从 i + 1 到 n - 1 的 所有 元素设为 nums[i]。该操作的成本为 (n - i - 1) * nums[i]。
操作的成本根据 nums[i] 的 当前 值计算。所选前缀或后缀中的每个元素都计入成本，即使该元素已经等于 nums[i]。
返回使 nums 中 所有 元素都相等所需的 最小总成本。
 */
class Solution4121 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        new Solution4121().minCost(nums);
    }

    public long minCost(int[] nums) {
        int n = nums.length;
        long ans = Long.MAX_VALUE;
        int start = 0;
        for (int i = 0; i < n; i++) {
            int num = nums[i];
            if (i == n - 1 || num != nums[i + 1]) {
                if (i > 0 && start < n - 1) {
                    ans = Math.min(ans, (long) (start + n - i - 1) * num);
                }
                start = i + 1;
            }
        }
        return ans;
    }

}
