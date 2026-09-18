package leetcode.problems;

/*
3259. 超级饮料的最大强化能量
来自未来的体育科学家给你两个整数数组 energyDrinkA 和 energyDrinkB，数组长度都等于 n。这两个数组分别代表 A、B 两种不同能量饮料每小时所能提供的强化能量。
你需要每小时饮用一种能量饮料来 最大化 你的总强化能量。然而，如果从一种能量饮料切换到另一种，你需要等待一小时来梳理身体的能量体系（在那个小时里你将不会获得任何强化能量）。
返回在接下来的 n 小时内你能获得的 最大 总强化能量。
注意 你可以选择从饮用任意一种能量饮料开始。
 */
class Solution3259 {
    public static void main(String[] args) {
        int[] energyDrinkA = new int[]{1, 3, 1};
        int[] energyDrinkB = new int[]{3, 1, 1};
        new Solution3259().maxEnergyBoost(energyDrinkA, energyDrinkB);
    }

    public long maxEnergyBoost(int[] energyDrinkA, int[] energyDrinkB) {
        int n = energyDrinkA.length;
        long[][] f = new long[n + 2][2];
        for (int i = 0; i < n; i++) {
            f[i + 2][0] = Math.max(f[i + 1][0], f[i][1]) + energyDrinkA[i];
            f[i + 2][1] = Math.max(f[i + 1][1], f[i][0]) + energyDrinkB[i];
        }
        return Math.max(f[n + 1][0], f[n + 1][1]);
    }

    public long maxEnergyBoost1(int[] energyDrinkA, int[] energyDrinkB) {
        int n = energyDrinkA.length;
        int[][] c = new int[][]{energyDrinkA, energyDrinkB};
        long[][] memo = new long[n][2];
        return Math.max(dfs(n - 1, 0, c, memo), dfs(n - 1, 1, c, memo));
    }

    private long dfs(int i, int j, int[][] c, long[][] memo) {
        if (i < 0) {
            return 0;
        }
        if (memo[i][j] > 0) {
            return memo[i][j];
        }
        return memo[i][j] = Math.max(dfs(i - 1, j, c, memo), dfs(i - 2, j ^ 1, c, memo)) + c[j][i];
    }


}
