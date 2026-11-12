package leetcode.problems;

/*
3789. 采购的最小花费
给你五个整数 cost1, cost2, costBoth, need1 和 need2。
有三种类型的物品可以购买：
类型 1 的物品花费 cost1，并仅满足类型 1 的需求 1 个单位。
类型 2 的物品花费 cost2，并仅满足类型 2 的需求 1 个单位。
类型 3 的物品花费 costBoth，同时满足类型 1 和类型 2 的需求各 1 个单位。
你需要购买足够的物品，使得：
满足类型 1 的总需求 至少 为 need1。
满足类型 2 的总需求 至少 为 need2。
返回满足这些需求的 最小 可能总花费。
 */
class Solution3789 {
    public static void main(String[] args) {
        int cost1 = 3;
        int cost2 = 2;
        int costBoth = 1;
        int need1 = 3;
        int need2 = 2;
        new Solution3789().minimumCost(cost1, cost2, costBoth, need1, need2);
    }

    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long res1 = (long) cost1 * need1 + (long) cost2 * need2; // 各买各的
        if (need1 > need2) {
            int tmp = need1;
            need1 = need2;
            need2 = tmp;
            cost2 = cost1;
        }
        long res2 = (long) costBoth * need2;
        long res3 = (long) costBoth * need1 + (long) cost2 * (need2 - need1); // 混合策略
        return Math.min(res1, Math.min(res2, res3));
    }
}
