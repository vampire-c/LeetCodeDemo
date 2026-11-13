package leetcode.problems;

/*
3693. 爬楼梯 II
你正在爬一个有 n + 1 级台阶的楼梯，台阶编号从 0 到 n。
你还得到了一个长度为 n 的 下标从 1 开始 的整数数组 costs，其中 costs[i] 是第 i 级台阶的成本。
从第 i 级台阶，你 只能 跳到第 i + 1、i + 2 或 i + 3 级台阶。
从第 i 级台阶跳到第 j 级台阶的成本定义为：costs[j] + (j - i)2
你从第 0 级台阶开始，初始 cost = 0。
返回到达第 n 级台阶所需的 最小 总成本。
 */
class Solution3693 {
    public static void main(String[] args) {
        int n = 4;
        int[] costs = new int[]{1, 2, 3, 4};
        new Solution3693().climbStairs(n, costs);
    }

    public int climbStairs(int n, int[] costs) {
        int f0 = 0;
        int f1 = 0;
        int f2 = 0;
        for (int c : costs) {
            int newF = Math.min(Math.min(f0 + 9, f1 + 4), f2 + 1) + c;
            f0 = f1;
            f1 = f2;
            f2 = newF;
        }
        return f2;
    }

    public int climbStairs2(int n, int[] costs) {
        int[] f = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int res = Integer.MAX_VALUE;
            for (int j = Math.max(i - 3, 0); j < i; j++) {
                res = Math.min(res, f[j] + (i - j) * (i - j));
            }
            f[i] = res + costs[i - 1];
        }
        return f[n];
    }

    public int climbStairs1(int n, int[] costs) {
        int[] memo = new int[n + 1];
        return dfs(n, costs, memo);
    }

    private int dfs(int i, int[] costs, int[] memo) {
        if (i == 0) {
            return 0;
        }
        if (memo[i] != 0) { // 之前计算过
            return memo[i];
        }
        int res = Integer.MAX_VALUE;
        for (int j = Math.max(i - 3, 0); j < i; j++) {
            res = Math.min(res, dfs(j, costs, memo) + (i - j) * (i - j));
        }
        res += costs[i - 1]; // costs[i-1] 与 j 无关, 可以提到循环外面
        return memo[i] = res; // 记忆化
    }


}
