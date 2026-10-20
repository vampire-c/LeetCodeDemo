package leetcode.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*
3348. 最小可整除数位乘积 II
给你一个字符串 num ，表示一个 正 整数，同时给你一个整数 t 。
如果一个整数 没有 任何数位是 0 ，那么我们称这个整数是 无零 数字。
请你返回一个字符串，这个字符串对应的整数是大于等于 num 的 最小无零 整数，
且 各数位之积 能被 t 整除。如果不存在这样的数字，请你返回 "-1" 。
 */
class Solution3348 {
    public static void main(String[] args) {
        String num = "1234";
        long t = 256;
        new Solution3348().smallestNumber(num, t);
    }

    public String smallestNumber(String num, long t) {
        long tmp = t;
        for (int i = 9; i > 1; i--) {
            while (tmp % i == 0) {
                tmp /= i;
            }
        }
        if (tmp > 1) {
            // t 包含大于 7 的质因子
            return "-1";
        }
        char[] s = num.toCharArray();
        int n = s.length;
        long[] leftT = new long[n + 1];
        leftT[0] = t;
        int i0 = n - 1;
        for (int i = 0; i < n; i++) {
            if (s[i] == '0') {
                i0 = i;
                break;
            }
            leftT[i + 1] = leftT[i] / gcd(leftT[i], s[i] - '0');
        }
        if (leftT[n] == 1) {
            // num 的数位之积已经是 t 的倍数
            return num;
        }

        // 假设答案和 num 一样长
        for (int i = i0; i >= 0; i--) {
            while (++s[i] <= '9') {
                long tt = leftT[i] / gcd(leftT[i], s[i] - '0');
                int k = 9;
                for (int j = n - 1; j > 1; j--) {
                    while (tt % k != 0) {
                        k--;
                    }
                    tt /= k;
                    s[j] = (char) ('0' + k);
                }
                if (tt == 1) {
                    return new String(s);
                }
            }
        }

        // 答案一定比 num 长
        StringBuilder ans = new StringBuilder();
        for (int i = 9; i > 1; i--) {
            while (t % i == 0) {
                ans.append((char) ('0' + i));
                t /= i;
            }
        }
        while (ans.length() <= n) {
            ans.append('1');
        }
        return ans.reverse().toString();
    }

    public String smallestNumber1(String num, long t) {
        long tmp = t;
        int cnt = 0;
        for (int p : new int[]{2, 3, 5, 7}) {
            while (tmp % p == 0) {
                tmp /= p;
                cnt++;
            }
        }
        if (tmp > 1) {
            // t 包含其他质因子
            return "-1";
        }
        // 补前导零（至少一个）
        cnt = Math.max(cnt - num.length() + 1, 1);
        num = "0".repeat(cnt) + num;

        int n = num.length();
        char[] ans = new char[n];
        Arrays.fill(ans, '0');

        Set<Long>[] vis = new HashSet[n];
        Arrays.setAll(vis, i -> new HashSet<>());

        dfs(0, t, true, cnt, num.toCharArray(), ans, vis);
        for (int i = 0; ; i++) {
            if (ans[i] != '0') {
                // 去掉前导零
                return new String(ans, i, n - i);
            }
        }
    }

    private boolean dfs(int i, long t, boolean isLimit, int cnt, char[] s, char[] ans, Set<Long>[] vis) {
        if (i == s.length) {
            return t == 1;
        }
        if (!isLimit && !vis[i].add(t)) {
            return false;
        }
        if (isLimit && i < cnt && dfs(i + 1, t, true, cnt, s, ans, vis)) {
            // 填 0（跳过）
            return true;
        }
        int low = isLimit ? s[i] - '0' : 0;
        for (int d = Math.max(low, 1); d <= 9; d++) {
            if (dfs(i + 1, t / gcd(t, d), isLimit && d == low, cnt, s, ans, vis)) {
                ans[i] = (char) ('0' + d);
                return true;
            }
        }
        return false;
    }

    private long gcd(long a, long b) {
        while (a != 0) {
            long tmp = a;
            a = b % a;
            b = tmp;
        }
        return b;
    }


}
