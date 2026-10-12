package leetcode.problems;

/*
2778. 特殊元素平方和
给你一个下标从 1 开始、长度为 n 的整数数组 nums 。
对 nums 中的元素 nums[i] 而言，如果 n 能够被 i 整除，即 n % i == 0 ，则认为 nums[i] 是一个 特殊元素 。
返回 nums 中所有 特殊元素 的 平方和 。
 */
class Solution2778 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4};
        new Solution2778().sumOfSquares(nums);
    }

    public int sumOfSquares(int[] nums) {
        int ans = 0;
        int n = nums.length;
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                ans += nums[i - 1] * nums[i - 1];
                if (i * i < n) {
                    ans += nums[n / i - 1] * nums[n / i - 1];
                }
            }
        }
        return ans;
    }

    public int sumOfSquares2(int[] nums) {
        int ans = 0;
        int n = nums.length;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                ans += nums[i - 1] * nums[i - 1];
            }
        }
        return ans;
    }

    public int sumOfSquares1(int[] nums) {
        int ans = 0;
        int n = nums.length;
        int idx = 1;
        for (int num : nums) {
            if (n % idx++ == 0) {
                ans += num * num;
            }
        }
        return ans;
    }
}
