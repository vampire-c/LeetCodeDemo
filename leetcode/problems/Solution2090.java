package leetcode.problems;


import java.util.Arrays;

class Solution2090 {
    public static void main(String[] args) {
        int[] nums = {7, 4, 3, 9, 1, 8, 5, 2, 6};
        new Solution2090().getAverages(nums, 3);
        // int[] nums = {100000};
        // new Solution2090().getAverages(nums, 0);
        // int[] nums = {1, 2, 3, 4};
        // new Solution2090().getAverages(nums, 2);
    }

    public int[] getAverages(int[] nums, int k) {
        int l = nums.length;
        int s = k * 2 + 1;
        int[] ans = new int[l];
        Arrays.fill(ans, -1);

        long sum = 0;

        for (int i = 0; i < l; i++) {
            sum += nums[i];
            if (i < 2 * k) {
                continue;
            }
            ans[i - k] = (int) (sum / s);
            sum -= nums[i - k * 2];
        }

        return ans;
    }
}
