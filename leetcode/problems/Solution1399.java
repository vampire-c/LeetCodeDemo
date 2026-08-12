package leetcode.problems;


import java.util.Arrays;

/*
给定一个整数 n 。
我们需要根据数字的数位和将 1 到 n 的数字分组。例如，数字 14 和 5 属于 同一 组，而数字 13 和 3 属于 不同 组。
返回最大组的数字数量，即元素数量 最多 的组。
 */
class Solution1399 {
    public static void main(String[] args) {
        new Solution1399().countLargestGroup(13);
    }

    public int countLargestGroup(int n) {
        char[] s = String.valueOf(n).toCharArray();
        int m = s.length;
        int[][] memo = new int[m][m * 9 + 1];
        for (int[] ints : memo) {
            Arrays.fill(ints, -1);
        }
        int maxCnt = 0;
        int ans = 0;
        for (int i = 1; i <= m * 9; i++) {
            int cnt = dfs(0, i, true, s, memo);
            if (cnt > maxCnt) {
                maxCnt = cnt;
                ans = 1;
            } else if (cnt == maxCnt) {
                ans++;
            }
        }
        return ans;
    }

    private int dfs(int i, int left, boolean limitHigh, char[] s, int[][] memo) {
        if (i == s.length) {
            return left == 0 ? 1 : 0;
        }
        if (!limitHigh && memo[i][left] != -1) {
            return memo[i][left];
        }

        int hi = limitHigh ? s[i] - '0' : 9;
        int res = 0;
        for (int d = 0; d <= Math.min(hi, left); d++) {
            res += dfs(i + 1, left - d, limitHigh && d == hi, s, memo);
        }
        if (!limitHigh) {
            memo[i][left] = res;
        }
        return res;
    }


    public int countLargestGroup1(int n) {
        int m = String.valueOf(n).length();
        int[] cnt = new int[m * 9 + 1];
        int maxCnt = 0;
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            int ds = calcDigitSum(i);
            cnt[ds]++;
            // 维护 maxCnt 以及 maxCnt 的出现次数
            if (cnt[ds] > maxCnt) {
                maxCnt = cnt[ds];
                ans = 1;
            } else if (cnt[ds] == maxCnt) {
                ans++;
            }
        }
        return ans;
    }

    private int calcDigitSum(int num) {
        int ds = 0;
        while (num > 0) {
            ds += num % 10;
            num /= 10;
        }
        return ds;
    }
}
