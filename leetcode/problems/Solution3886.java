package leetcode.problems;

/*
3886. 可排序整数求和
给你一个长度为 n 的整数数组 nums。
如果一个整数 k 满足以下条件，则称其为 可排序整数：k 是 n 的 因数，且可以通过依次执行以下操作将 nums 排序为 非递减顺序：
 将 nums 划分为长度为 k 的 连续子数组。
 独立地对每个子数组进行循环移动（左移或右移任意次数）。
返回所有可能的可排序整数 k 的和。
子数组 是数组中的一个连续、非空元素序列。
 */
class Solution3886 {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 1, 2};
        new Solution3886().sortableIntegers(nums);
    }

    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] nextDec = new int[n]; // nums[nextDec[i]] > nums[nextDec[i] + 1]
        nextDec[n - 1] = n;
        int p = n;
        // 对于每个 i, 记录下一个递减的位置
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] > nums[i + 1]) {
                p = i;
            }
            nextDec[i] = p;
        }
        int ans = 0;
        // 枚举 n 的因子 k
        for (int k = 1; k * k <= n; k++) {
            if (n % k == 0) {
                ans += solve(k, nums, nextDec);
                if (k * k < n) {
                    ans += solve(n / k, nums, nextDec);
                }
            }
        }
        return ans;
    }

    private int solve(int k, int[] nums, int[] nextDec) {
        int lastMax = 0; // 上一段的最大值
        for (int r = k - 1; r < nums.length; r += k) {
            int l = r - k + 1;
            int m = nextDec[l];
            if (m >= r) {
                // [l, r] 是递增的, 最小值为 nums[l], 最大值为 nums[r]
                // 最小值必须 >= 上一段的最大值
                if (nums[l] < lastMax) {
                    return 0;
                }
                lastMax = nums[r];
            } else {
                // [l, m] 是第一段, [m+1, r] 是第二段
                // 第二段必须是递增的, 且第二段的最小值必须 >= 上一段的最大值, 且第二段的最大值必须 <= 第一段的最小值
                if (nextDec[m + 1] < r || nums[m + 1] < lastMax || nums[r] > nums[l]) {
                    return 0;
                }
                lastMax = nums[m];
            }
        }
        return k;
    }

}
