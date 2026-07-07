package leetcode.problems;

/*
给你一个整数数组 prices ，表示一支股票的历史每日股价，其中 prices[i] 是这支股票第 i 天的价格。

一个 平滑下降的阶段 定义为：对于 连续一天或者多天 ，每日股价都比 前一日股价恰好少 1 ，这个阶段第一天的股价没有限制。

请你返回 平滑下降阶段 的数目。
 */
class Solution2110 {
    public static void main(String[] args) {

        int[] prices = new int[100000];

        int t = 10000;
        for (int i = 0; i < prices.length; i++) {
            prices[i] = t--;
        }
        long descentPeriods = new Solution2110().getDescentPeriods(prices);
        System.out.println(descentPeriods);
    }

    public long getDescentPeriods(int[] prices) {
        long ans = 0;
        long temp = 0;
        for (int i = 0; i < prices.length; i++) {
            if (i > 0 && prices[i - 1] - prices[i] == 1) {
                temp++;
            } else {
                temp = 1;
            }
            ans += temp;
        }
        return ans;
    }

    public long getDescentPeriods1(int[] prices) {
        long ans = 0;
        long temp = 1;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i - 1] - prices[i] == 1) {
                temp++;
            } else {
                ans += temp * (temp + 1) / 2;
                temp = 1;
            }
        }
        return ans + temp * (temp + 1) / 2;
    }

}
