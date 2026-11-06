package leetcode.problems.lcp;

/*
LCP 06. 拿硬币
桌上有 n 堆力扣币，每堆的数量保存在数组 coins 中。我们每次可以选择任意一堆，拿走其中的一枚或者两枚，求拿完所有力扣币的最少次数。
 */
class SolutionLCP006 {
    public static void main(String[] args) {
        int[] coins = new int[]{4, 2, 1};
        new SolutionLCP006().minCount(coins);
    }

    public int minCount(int[] coins) {
        int ans = 0;
        for (int coin : coins) {
            ans += (coin + 1) / 2;
        }
        return ans;
    }

    public int minCount2(int[] coins) {
        int ans = 0;
        for (int coin : coins) {
            ans += coin / 2 + coin % 2;
        }
        return ans;
    }

    public int minCount1(int[] coins) {
        int ans = 0;
        for (int coin : coins) {
            if (coin % 2 == 0) {
                ans += coin / 2;
            } else {
                ans += coin / 2;
                ans++;
            }
        }
        return ans;
    }
}
