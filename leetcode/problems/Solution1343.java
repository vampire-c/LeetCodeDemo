package leetcode.problems;

/*
给你一个整数数组 arr 和两个整数 k 和 threshold 。
请你返回长度为 k 且平均值大于等于 threshold 的子数组数目。
 */
class Solution1343 {
    public static void main(String[] args) {
        int[] ints = {2, 2, 2, 2, 5, 5, 5, 8};
        new Solution1343().numOfSubarrays(ints, 3, 4);
        // int[] ints = {11, 13, 17, 23, 29, 31, 7, 5, 2, 3};
        // new Solution1343().numOfSubarrays(ints, 3, 5);
        // int[] ints = {1, 1, 1, 1, 1};
        // new Solution1343().numOfSubarrays(ints, 1, 0);
    }

    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int target = k * threshold;
        int ans = 0;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            int left = i - k + 1;
            if (left < 0) {
                continue;
            }
            if (sum >= target) {
                ans++;
            }
            sum -= arr[left];
        }
        return ans;
    }

    public int numOfSubarrays3(int[] arr, int k, int threshold) {
        int ans = 0;
        int s = 0;
        for (int i = 0; i < arr.length; i++) {
            s += arr[i];
            if (i < k - 1) {
                continue;
            }
            if (s >= k * threshold) {
                ans++;
            }
            s -= arr[i - k + 1];
        }
        return ans;
    }

    public int numOfSubarrays2(int[] arr, int k, int threshold) {
        int al = arr.length;
        threshold *= k;
        int ans = 0;
        int sum = 0;
        for (int i = 0; i < k - 1; i++) {
            sum += arr[i];
        }
        for (int i = k - 1; i < al; i++) {
            sum += arr[i];
            if (sum >= threshold) {
                ans++;
            }
            sum -= arr[i - k + 1];
        }

        return ans;
    }

    public int numOfSubarrays1(int[] arr, int k, int threshold) {
        int target = k * threshold;
        int ans = 0;
        int sum = 0;
        for (int i = 0; i < k - 1; i++) {
            sum += arr[i];
        }
        for (int i = k - 1; i < arr.length; i++) {
            sum += arr[i];
            if (sum >= target) {
                ans++;
            }
            sum -= arr[i - k + 1];
        }
        return ans;
    }
}
