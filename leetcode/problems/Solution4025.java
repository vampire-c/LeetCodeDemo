package leetcode.problems;

/*
4025. 交通灯的最大等待时间
给你一个整数 period 和一个整数数组 lights，其中 lights[i] 表示第 ith 个交通信号灯绿灯阶段的持续时间（单位为秒）。
在时间 0，所有交通信号灯均从绿灯阶段开始运行。它们的周期是同步的：所有交通信号灯会同时开始新的周期，并且每个周期的持续时间恰好为 period 秒。因此，第 ith 个交通信号灯的红灯阶段持续 period - lights[i] 秒。
另给你一个整数数组 arrivalTime，其中 arrivalTime[j] 表示第 jth 辆汽车的到达时间（单位为秒）。
每辆汽车必须被分配到恰好一个交通信号灯。多辆汽车可以被分配到同一个交通信号灯。绿灯亮起时，任意数量的汽车都可以同时通过同一个交通信号灯。汽车之间不会互相阻挡或造成延误。
对于被分配到第 ith 个交通信号灯的汽车 j，令 r = arrivalTime[j] % period。如果 r < lights[i]，则其等待时间为 0。否则，其等待时间为 period - r。
一种分配方案的惩罚值是所有汽车等待时间中的最大值。
返回一个整数，表示可能得到的最小惩罚值。
 */
class Solution4025 {
    public static void main(String[] args) {
        int period = 8;
        int[] lights = new int[]{2, 3};
        int[] arrivalTime = new int[]{2, 5, 8, 11};
        new Solution4025().minPenalty(period, lights, arrivalTime);
    }

    public int minPenalty(int period, int[] lights, int[] arrivalTime) {
        int ans = 0;
        int lightMax = 0;
        for (int light : lights) {
            lightMax = Math.max(lightMax, light);
        }
        for (int arrival : arrivalTime) {
            arrival %= period;
            if (arrival >= lightMax) {
                ans = Math.max(ans, period - arrival);
            }
        }
        return ans;
    }
}
