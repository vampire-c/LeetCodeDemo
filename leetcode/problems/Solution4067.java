package leetcode.problems;

/*
4067. 数对和受限的最长子数组
给你一个整数数组 nums。
如果不存在三个 互不相同 的下标 i、j 和 k，满足 l <= i, j, k <= r 且：
 nums[i] + nums[j] == nums[k]
则 子数组 nums[l..r] 是 有效 子数组。
返回 nums 中有效子数组的 最大 长度。
子数组 是数组中一个连续 非空 元素序列。
 */
class Solution4067 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 3, 5, 3, 2, 1};
        new Solution4067().maxSubarray(nums);
    }

    public int maxSubarray(int[] nums) {
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }

        int[] cnt = new int[mx * 2 + 1];
        int left = 0;
        int ans = 0;

        // 枚举有效子数组的右端点为 i,那么左端点 left 最小是多少?
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];

            // x 进入窗口前, 先判断
            // 如果窗口中有两数之和等于 x,或者两数之差等于 x,那么必须缩小窗口
            while (cnt[x] > 0) {
                int y = nums[left];
                left++;
                for (int j = left; j < i; j++) {
                    int z = nums[j];
                    cnt[y + z]--;
                    cnt[Math.abs(y - z)]--;
                }
            }

            // x 进入窗口
            for (int j = left; j < i; j++) {
                int y = nums[j];
                cnt[x + y]++;
                cnt[Math.abs(x - y)]++;
            }

            // 用子数组 [left,i] 的长度更新答案的最大值
            ans = Math.max(ans, i - left + 1);
        }
        return ans;
    }

    public int maxSubarray1(int[] nums) {
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }

        int[] cntS = new int[mx * 2 + 1];
        int[] cntD = new int[mx + 1];
        int left = 0;
        int ans = 0;

        // 枚举有效子数组的右端点为 i,那么左端点 left 最小是多少?
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];

            // x 进入窗口前, 先判断
            // 如果窗口中有两数之和等于 x,或者两数之差等于 x,那么必须缩小窗口
            while (cntS[x] > 0 || cntD[x] > 0) {
                int y = nums[left];
                left++;
                for (int j = left; j < i; j++) {
                    int z = nums[j];
                    cntS[y + z]--;
                    cntD[Math.abs(y - z)]--;
                }
            }

            // x 进入窗口
            for (int j = left; j < i; j++) {
                int y = nums[j];
                cntS[x + y]++;
                cntD[Math.abs(x - y)]++;
            }

            // 用子数组 [left,i] 的长度更新答案的最大值
            ans = Math.max(ans, i - left + 1);
        }
        return ans;
    }
}
