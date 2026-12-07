package leetcode.math;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;


/*
Q1. 判断能否形成等差数列
给你一个数字数组 arr 。
如果一个数列中，任意相邻两项的差总等于同一个常数，那么这个数列就称为 等差数列 。
如果可以重新排列数组形成等差数列，请返回 true ；否则，返回 false 。
 */
class Solution1Q1 {
    public static void main(String[] args) {
        int[] arr = new int[]{3, 5, 1};
        new Solution1Q1().canMakeArithmeticProgression(arr);
    }

    public boolean canMakeArithmeticProgression(int[] arr) {
        int mn = Integer.MAX_VALUE;
        int mx = Integer.MIN_VALUE;
        for (int x : arr) {
            mn = Math.min(mn, x);
            mx = Math.max(mx, x);
        }
        if (mn == mx) {
            // 特殊情况:公差为0的等差数列
            return true;
        }
        int n = arr.length;
        if ((mx - mn) % (n - 1) > 0) {
            // 公差必须是整数
            return false;
        }
        // 公差
        int d = (mx - mn) / (n - 1);
        boolean[] has = new boolean[n];
        for (int x : arr) {
            int k = (x - mn) / d;
            if ((x - mn) % d > 0 || has[k]) {
                // k 不是整数或者之前遇到过
                return false;
            }
            has[k] = true;
        }
        return true;
    }

    public boolean canMakeArithmeticProgression2(int[] arr) {
        int mn = Integer.MAX_VALUE;
        int mx = Integer.MIN_VALUE;
        Set<Integer> set = new HashSet<>();
        for (int x : arr) {
            set.add(x);
            mn = Math.min(mn, x);
            mx = Math.max(mx, x);
        }
        if (mn == mx) {
            // 特殊情况:公差为0的等差数列
            return true;
        }
        if ((mx - mn) % (arr.length - 1) > 0) {
            // 公差必须是整数
            return false;
        }
        // 公差
        int d = (mx - mn) / (arr.length - 1);

        // 检查 mn, mn+d, mn+2d ... mx 每个数是否都在(注意这一共有n个数)
        // mn 和 mx 已经有无需检查
        for (int x = mn + d; x < mx; x += d) {
            if (!set.contains(x)) {
                return false;
            }
        }
        return true;
    }

    public boolean canMakeArithmeticProgression1(int[] arr) {
        Arrays.sort(arr);
        int x = arr[1] - arr[0];
        for (int i = 2; i < arr.length; i++) {
            if (arr[i] - arr[i - 1] != x) {
                return false;
            }
        }
        return true;
    }
}
