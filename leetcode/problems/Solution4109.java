package leetcode.problems;

import java.util.Arrays;

/*
4109. 统计有效后缀排序的数量 II
给你两个整数数组 nums 和 target，长度分别为 n 和 m，其中 n <= m。
对于每个下标 i，考虑将原数组的 后缀 nums[i..n - 1] 按 非递增顺序 排序。
返回一个长度为 m - n + 1 的整数数组 ans，其中 ans[k] 表示使排序后的数组等于 target[k..k + n - 1] 的下标 i 的数量。
数组的 后缀 是从任意下标开始并延伸至数组末尾的子数组。
 */
class Solution4109 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 2, 3};
        int[] target = new int[]{2, 2, 3, 2, 1, 3, 2, 2};
        new Solution4109().countSuffix(nums, target);
    }

    public int[] countSuffix(int[] nums, int[] target) {
        boolean[] validL = findAnagrams(target, nums);
        int n = nums.length;
        int m = target.length;
        int[] s = Arrays.copyOf(nums, n + m);
        System.arraycopy(target, 0, s, n, m);
        int[] z = calcZ(s);

        int[] lastInc = new int[m];
        for (int i = 1; i < m; i++) {
            if (target[i - 1] < target[i]) {
                lastInc[i] = i;
            } else {
                lastInc[i] = lastInc[i - 1];
            }
        }

        int[] ans = new int[validL.length];
        for (int k = 0; k < validL.length; k++) {
            if (validL[k]) {
                ans[k] = Math.max(Math.min(z[n + k], n - 1) - Math.max(lastInc[k + n - 1] - k, 0) + 1, 0);
            }
        }
        return ans;
    }

    private boolean[] findAnagrams(int[] s, int[] p) {
        int mx = 0;
        for (int x : s) {
            mx = Math.max(mx, x);
        }
        for (int x : p) {
            mx = Math.max(mx, x);
        }
        int[] diff = new int[mx + 1];
        for (int x : p) {
            diff[x]++;
        }
        boolean[] validL = new boolean[s.length - p.length + 1];
        int left = 0;
        for (int right = 0; right < s.length; right++) {
            int x = s[right];
            diff[x]--;
            while (diff[x] < 0) {
                diff[s[left]]++;
                left++;
            }
            if (right - left + 1 == p.length) {
                validL[left] = true;
            }
        }
        return validL;
    }

    private int[] calcZ(int[] s) {
        int n = s.length;
        int[] z = new int[n];
        int boxL = 0;
        int boxR = 0;
        for (int i = 1; i < n; i++) {
            if (i<=boxR) {
                z[i] = Math.min(z[i - boxL], boxR - i + 1);
            }
            while (i + z[i] < n && s[z[i]] == s[i + z[i]]) {
                boxL = i;
                boxR = i + z[i];
                z[i]++;
            }
        }
        return z;
    }
}
