package leetcode.problems;

/*
给你一个整数数组 prices ，其中 prices[i] 表示某支股票第 i 天的价格。

在每一天，你可以决定是否购买和/或出售股票。你在任何时候 最多 只能持有 一股 股票。然而，你可以在 同一天 多次买卖该股票，但要确保你持有的股票不超过一股。

返回 你能获得的 最大 利润 。
 */
class Solution0122 {
    public static void main(String[] args) {
        int maxProfit = new Solution0122().maxProfit(new int[] { 7, 1, 5, 3, 6, 4 });
        System.out.println(maxProfit);
    }

    public int maxProfit2(int[] prices) {
        int noStock = 0;// 第一天不持有股票时的利润
        int holdStock = -prices[0];// 第一天持有股票时的利润
        for (int i = 1; i < prices.length; i++) {
            noStock = Math.max(noStock, holdStock + prices[i]);
            // 状态转移方程：第i天不持有股票 = max(前一天不持有, 前天持有+今天卖出价格)
            holdStock = Math.max(holdStock, noStock - prices[i]);
            // 状态转移方程：第i天持有股票 = max(前一天持有, 前天不持有-今天买入价格)
        }
        return noStock;
    }

    public int maxProfit1(int[] prices) {
        int[][] dp = new int[prices.length][2];
        dp[0][0] = 0;// 表示第1天不持有股票时的利润
        dp[0][1] = -prices[0];// 表示第1天持有股票时的利润
        for (int i = 1; i < prices.length; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][0] + prices[i]);
            // 状态转移方程：第i天不持有股票 = max(前一天也不持有, 前一天持有+今天卖出价格)
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][1] - prices[i]);
            // 状态转移方程：第i天持有股票 = max(前一天也持有, 前一天不持有-今天买入价格)
        }
        return dp[prices.length - 1][1];
    }

    public int maxProfit(int[] prices) {
        int ans = 0;
        for (int i = 1; i < prices.length; i++) {
            ans += Math.max(0, prices[i] - prices[i - 1]);
        }
        return ans;
    }
}
