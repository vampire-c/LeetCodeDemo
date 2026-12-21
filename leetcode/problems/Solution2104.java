package leetcode.problems;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/*
2104. 子数组范围和
给你一个整数数组 nums 。nums 中，子数组的 范围 是子数组中最大元素和最小元素的差值。
返回 nums 中 所有 子数组范围的 和 。
子数组是数组中一个连续 非空 的元素序列。
 */
class Solution2104 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        new Solution2104().subArrayRanges(nums);
    }

    public long subArrayRanges(int[] nums) {
        long ans = solve(nums);
        for (int i = 0; i < nums.length; i++) {
            nums[i] *= -1;
        }
        return ans + solve(nums);
    }

    public long solve(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(right, n);

        int[] st = new int[n + 1];
        st[0] = -1;
        int top = 0;

        for (int i = 0; i < n; i++) {
            while (top > 0 && nums[st[top]] <= nums[i]) {
                right[st[top--]] = i;
            }
            left[i] = st[top];
            st[++top] = i;
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans += (long) (i - left[i]) * (right[i] - i) * nums[i];
        }
        return ans;
    }

    public long solve1(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(right, n);
        Deque<Integer> st = new ArrayDeque<>();
        st.push(-1);
        for (int i = 0; i < n; i++) {
            while (st.size() > 1 && nums[st.peek()] <= nums[i]) {
                right[st.pop()] = i;
            }
            left[i] = st.peek();
            st.push(i);
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans += (long) (i - left[i]) * (right[i] - i) * nums[i];
        }
        return ans;
    }


    public long subArrayRanges1(int[] nums) {
        long ans = 0;
        for (int i = 0; i < nums.length; i++) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            for (int j = i; j < nums.length; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                ans += max - min;
            }
        }
        return ans;
    }
}
