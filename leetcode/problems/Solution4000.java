package leetcode.problems;

import java.util.Arrays;

/*
给你两个非负整数 n 和 s。
返回满足下述条件的 最大 整数：
最多有 n 位数字。
其各位数字之和等于 s 。
如果不存在这样的整数，则返回 -1。
 */
class Solution4000 {
    public static void main(String[] args) {
        int n = 2;
        int s = 9;
        new Solution4000().largestInteger(n, s);
    }

    public int largestInteger(int n, int s) {
        if (s > n * 9) {
            return -1;
        }
        int ans = (int) Math.pow(10, s / 9) - 1;
        if (s % 9 > 0) {
            ans = ans * 10 + s % 9;
            n--;
        }
        return ans * (int) Math.pow(10, n - s / 9);
    }

    public int largestInteger2(int n, int s) {
        if (s > n * 9) {
            return -1;
        }
        int ans = 0;
        while (n-- > 0) {
            int d = Math.min(s, 9);
            ans = ans * 10 + d;
            s -= d;
        }
        return ans;
    }

    public int largestInteger1(int n, int s) {
        if (s > n * 9) {
            return -1;
        }
        if (s == 0) {
            return 0;
        }
        char[] res = new char[n];
        Arrays.fill(res, '0');
        for (int i = 0; i < n; i++) {
            if (s <= 9) {
                res[i] += s;
                break;
            }
            res[i] = '9';
            s -= 9;
        }
        return Integer.parseInt(new String(res));
    }
}
