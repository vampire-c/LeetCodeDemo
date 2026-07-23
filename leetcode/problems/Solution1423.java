package leetcode.problems;

/*
几张卡牌 排成一行，每张卡牌都有一个对应的点数。点数由整数数组 cardPoints 给出。
每次行动，你可以从行的开头或者末尾拿一张卡牌，最终你必须正好拿 k 张卡牌。
你的点数就是你拿到手中的所有卡牌的点数之和。
给你一个整数数组 cardPoints 和整数 k，请你返回可以获得的最大点数。
 */
class Solution1423 {
    public static void main(String[] args) {
        int[] ints = {1, 2, 3, 4, 5, 6, 1};
        new Solution1423().maxScore(ints, 3);
    }

    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int m = n - k;
        int sum = 0;
        for (int i = 0; i < m; i++) {
            sum += cardPoints[i];
        }
        int mins = sum;
        int total = sum;
        for (int i = m; i < n; i++) {
            total += cardPoints[i];
            sum += cardPoints[i] - cardPoints[i - m];
            mins = Math.min(mins, sum);
        }
        return total - mins;
    }

}
