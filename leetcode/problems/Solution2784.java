package leetcode.problems;

/*
给你一个整数数组 nums ，如果它是数组 base[n] 的一个排列，我们称它是个 好 数组。
base[n] = [1, 2, ..., n - 1, n, n] （换句话说，它是一个长度为 n + 1 且包含 1 到 n - 1 恰好各一次，包含 n  两次的一个数组）。比方说，base[1] = [1, 1] ，base[3] = [1, 2, 3, 3] 。
如果数组是一个好数组，请你返回 true ，否则返回 false 。
注意：数组的排列是这些数字按任意顺序排布后重新得到的数组。
 */
class Solution2784 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 1, 3};
        new Solution2784().isGood(nums);
    }

    public boolean isGood(int[] nums) {
        int n = nums.length - 1;
        int cntN = 0;
        for (int x : nums) {
            x = Math.abs(x);
            if (x > n ||
                    x == n && cntN > 1 ||
                    x < n && nums[x] < 0) { // x之前遇到过，现在又遇到了，所以x的出现次数至少是21
                return false;
            }
            if (x == n) {
                cntN++;
            } else {
                nums[x] = -nums[x];// 标记x遇到过
            }
        }
        return true;
    }

    public boolean isGood1(int[] nums) {
        int n = nums.length - 1;
        int[] cnt = new int[n + 1];
        for (int x : nums) {
            if (x > n ||
                    x == n && cnt[x] > 1 || // cnt[x]加一之前>1，加一之后>2
                    x < n && cnt[x] > 0) {  // cnt[x]加一之前>0，加一之后>1
                return false;
            }
            cnt[x]++;
        }
        return true;
    }
}
