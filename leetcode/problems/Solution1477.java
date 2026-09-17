package leetcode.problems;

/*
1477. 找两个和为目标值且不重叠的子数组
给你一个整数数组 arr 和一个整数值 target 。
请你在 arr 中找 两个互不重叠的子数组 且它们的和都等于 target 。可能会有多种方案，请你返回满足要求的两个子数组长度和的 最小值 。
请返回满足要求的最小长度和，如果无法找到这样的两个子数组，请返回 -1 。
 */
class Solution1477 {
    public static void main(String[] args) {
        int[] arr = {3, 2, 2, 4, 3};
        int target = 3;
        new Solution1477().minSumOfLengths(arr, target);
    }

    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        int ans = n + 1;
        // preMin[i]表示右端点<i的和为target的最短子数组长度
        // 不存在子数组时，长度设为n+1
        int[] preMin = new int[n + 1];
        preMin[0] = n + 1;
        int minLen = n + 1;
        int sum = 0;
        int l = 0;
        for (int r = 0; r < n; r++) {
            sum += arr[r];
            while (sum > target) {
                sum -= arr[l];
                l++;
            }
            if (sum == target) {
                // 枚举第二个子数组的右端点为r，用滑动窗口算出此时第二个子数组的左端点为l
                // 那么第一个子数组的右端点必须<l
                ans = Math.min(ans, preMin[l] + r - l + 1);
                minLen = Math.min(minLen, r - l + 1);
                // 维护遍历过的和为target的子数组的最短长度
            }
            preMin[r + 1] = minLen;
            // 保存此时此刻的minLen
        }
        return ans > n ? -1 : ans;
    }

    public int minSumOfLengths1(int[] arr, int target) {
        int n = arr.length;
        // sufMin[i]表示左端点>=i的和为target的最短子数组长度
        // 不存在子数组时，长度设为n+1
        int[] sufMin = new int[n];
        int minLen = n + 1;
        int sum = 0;
        int r = n - 1;
        for (int l = n - 1; l > 0; l--) {
            sum += arr[l];
            while (sum > target) {
                sum -= arr[r];
                r--;
            }
            if (sum == target) {
                minLen = Math.min(minLen, r - l + 1);
                // 维护遍历过的和为target的子数组的最短长度
            }
            sufMin[l] = minLen;
            // 保存此时此刻的minLen
        }
        int ans = n + 1;
        sum = 0;
        int l = 0;
        for (r = 0; r < n - 1; r++) {
            sum += arr[r];
            while (sum > target) {
                sum -= arr[l];
                l++;
            }
            if (sum == target) {
                ans = Math.min(ans, r - l + 1 + sufMin[r + 1]);
            }
        }
        return ans > n ? -1 : ans;
    }
}
