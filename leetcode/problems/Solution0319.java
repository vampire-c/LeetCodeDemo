package leetcode.problems;

import java.util.Arrays;

/*
319. 灯泡开关
初始时有 n 个灯泡处于关闭状态。第一轮，你将会打开所有灯泡。接下来的第二轮，你将会每两个灯泡关闭第二个。
第三轮，你每三个灯泡就切换第三个灯泡的开关（即，打开变关闭，关闭变打开）。第 i 轮，你每 i 个灯泡就切换第 i 个灯泡的开关。直到第 n 轮，你只需要切换最后一个灯泡的开关。
找出并返回 n 轮后有多少个亮着的灯泡。
 */
class Solution0319 {
    public static void main(String[] args) {
        int n = 3;
        new Solution0319().bulbSwitch(n);
    }

    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }

    public int bulbSwitch1(int n) {
        boolean[] dp = new boolean[n + 1];
        int l = n + 1;
        Arrays.fill(dp, true);
        dp[0] = false;
        for (int i = 2; i < l; i += 2) {
            dp[i] = false;
        }
        for (int i = 3; i < l; i++) {
            for (int j = i; j < l; j += i) {
                dp[j] = !dp[j];
            }
        }
        int ans = 0;
        for (boolean b : dp) {
            if (b) {
                ans++;
            }
        }
        return ans;
    }
}
