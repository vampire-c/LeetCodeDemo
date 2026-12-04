package leetcode.problems;

import java.util.Arrays;

/*
4127. 最大广告牌收益
给你一个 严格递增 的整数数组 positions，其中 positions[i] 是城市 i 在一条直线上的位置，以及一个整数数组 revenue，其中 revenue[i] 是在城市 i 建造普通广告牌所能获得的收益。
同时给你两个整数 gap 和 boost。
你可以在每个城市 最多 建造一个广告牌。任意两个广告牌之间的距离必须 至少 为 gap，其中城市 i 和城市 j 之间的距离为 abs(positions[i] - positions[j])。
你 最多 可以将其中一个建造的广告牌设为 数字广告牌 。
在城市 i 的数字广告牌可以获得 boost * revenue[i] 的收益，而不是 revenue[i]，但它与任何其他广告牌之间的距离必须 至少 为 2 * gap。
返回所能获得的 最大 总收益。
如果一个数组的每个元素都 严格大于 它 前一个 元素（如果存在），则称该数组是 严格递增 的。
 */
class Solution4127 {
    public static void main(String[] args) {
        int[] positions = new int[]{1, 5, 9};
        int[] revenue = new int[]{2, 3, 4};
        int gap = 4;
        int boost = 2;
        new Solution4127().maxRevenue(positions, revenue, gap, boost);
    }


    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;
        long[][] f = new long[n + 1][3];
        int k = 0;
        int k2 = 0;
        for (int i = 0; i < n; i++) {
            int p = positions[i];
            while (positions[k] <= p - gap) {
                k++;
            }
            while (positions[k2] <= p - gap * 2) {
                k2++;
            }
            int r = revenue[i];
            f[i + 1][0] = Math.max(f[i][0], f[k][0] + r);
            f[i + 1][1] = Math.max(f[i][1], f[k2][0] + (long) boost * r);
            f[i + 1][2] = Math.max(f[i][2], Math.max(f[k][2], f[k2][1]) + r);
        }
        return Math.max(f[n][1], f[n][2]);
    }

    public long maxRevenue1(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;
        long[][] f = new long[n + 1][3];
        for (int i = 0; i < n; i++) {
            int p = positions[i];
            // positions 没有重复元素,可以用库函数二分
            int k = Arrays.binarySearch(positions, 0, i, p - gap + 1);
            if (k < 0) {
                k = ~k;
            }
            int k2 = Arrays.binarySearch(positions, 0, i, p - gap * 2 + 1);
            if (k2 < 0) {
                k2 = ~k2;
            }
            int r = revenue[i];
            // 状态转移中，为什么是 k 不是 k+1：上面算出了 > p-gap 的下标，-1 后得到 <= p-gap 的下标，但由于转移方程中还要 +1，抵消了
            f[i + 1][0] = Math.max(f[i][0], f[k][0] + r);
            f[i + 1][1] = Math.max(f[i][1], f[k2][0] + (long) boost * r);
            f[i + 1][2] = Math.max(f[i][2], Math.max(f[k][2], f[k2][1]) + r);
        }
        return Math.max(f[n][1], f[n][2]);
    }
}
