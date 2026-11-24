package leetcode.problems;

import java.util.Arrays;

/*
3411. 最长乘积等价子数组
给你一个由 正整数 组成的数组 nums。
如果一个数组 arr 满足 prod(arr) == lcm(arr) * gcd(arr)，则称其为 乘积等价数组 ，其中：
  prod(arr) 表示 arr 中所有元素的乘积。
  gcd(arr) 表示 arr 中所有元素的最大公因数 (GCD)。
  lcm(arr) 表示 arr 中所有元素的最小公倍数 (LCM)。
返回数组 nums 的 最长 乘积等价 子数组 的长度。
 */
class Solution3411 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 1, 2, 1, 1, 1};
        new Solution3411().maxLength1(nums);
    }

    public int maxLength(int[] nums) {
        int ans = 2;
        int mul = 1;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            while (gcd(mul, nums[right]) > 1) {
                mul /= nums[left];
                left++;
            }
            mul *= nums[right];
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }

    public int maxLength1(int[] nums) {
        int max = Arrays.stream(nums).max().getAsInt();
        int allLcm = 1;
        for (int x : nums) {
            allLcm = lcm(allLcm, x);
        }
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            int prod = 1;
            int gcd = 0;
            int lcm = 1;
            for (int j = i; j < nums.length && prod <= allLcm * max; j++) {
                int x = nums[j];
                prod *= x;
                gcd = gcd(gcd, x);
                lcm = lcm(lcm, x);
                if (prod == lcm * gcd) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }

        return ans;
    }

    private int gcd(int a, int b) {
        while (a != 0) {
            int tmp = a;
            a = b % a;
            b = tmp;
        }
        return b;
    }

    private int lcm(int a, int b) {
        int g = gcd(a, b);
        return a / g * b;
    }
}
