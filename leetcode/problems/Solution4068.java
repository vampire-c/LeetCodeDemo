package leetcode.problems;

import java.util.Arrays;

/*
4068. 考虑空闲时间的会议最大收益
给你一个二维整数数组 meetings，其中 meetings[i] = [starti, endi, revenuei] 表示一场会议从时间 starti 开始，
在时间 endi 结束，并可获得 revenuei 的收益。
所有会议均采用 左闭右开区间 [start, end) 表示，因此仅在端点处相接的会议 不视为 重叠。
你可以选择任意一个会议 非空子集 ，所选会议两两不重叠。每选择一场会议，你都可以获得该会议对应的收益。
将所选会议按照 开始时间递增 的顺序排列。对于该顺序中每一对相邻会议，你还可以根据它们之间的空闲时间获得额外收益，
每单位空闲时间获得 1 单位收益。空闲时间等于后一场会议的开始时间减去前一场会议的结束时间。
最早一场所选会议开始之前，以及最晚一场所选会议结束之后的空闲时间不会产生收益。如果只选择一场会议，则不会获得任何空闲时间收益。
返回可以获得的 最大总收益 。数组的 子集 是从数组中选择若干元素得到的集合。
 */
class Solution4068 {
    public static void main(String[] args) {
        int[][] meetings = new int[][]{{2, 5, 4}, {6, 8, 3}};
        new Solution4068().maxEarnings(meetings);
    }

    public long maxEarnings(int[][] meetings) {
        // 按结束时间从小到大排序
        Arrays.sort(meetings, (a, b) -> a[1] - b[1]);
        int end0 = meetings[0][1];

        // preMax[i+1] = [0,i] 中的 f[j]-end[j] 的前缀最大值
        int n = meetings.length;
        long[] preMax = new long[n + 1];
        preMax[0] = Long.MIN_VALUE;
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int[] m = meetings[i];
            int start = m[0];
            int end = m[1];
            int revenue = m[2];
            long f = revenue;
            if (start >= end0) {
                // 左边有会议
                int j = search(meetings, i, start);
                f += preMax[j + 1] + start;
            }
            ans = Math.max(ans, f);
            preMax[i + 1] = Math.max(preMax[i], f - end);
        }
        return ans;
    }

    // 返回满足 end[j]<=upper 的最大 j
    private int search(int[][] meetings, int right, int upper) {
        int left = -1;
        while (left + 1 < right) {
            int mid = (left + right) >>> 1;
            if (meetings[mid][1] <= upper) {
                left = mid;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
