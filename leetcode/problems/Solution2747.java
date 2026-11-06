package leetcode.problems;

import java.util.Arrays;

/*
2747. 统计没有收到请求的服务器数目
给你一个整数 n ，表示服务器的总数目，再给你一个下标从 0 开始的 二维 整数数组 logs ，
其中 logs[i] = [server_id, time] 表示 id 为 server_id 的服务器在 time 时收到了一个请求。
同时给你一个整数 x 和一个下标从 0 开始的整数数组 queries  。
请你返回一个长度等于 queries.length 的数组 arr ，
其中 arr[i] 表示在时间区间 [queries[i] - x, queries[i]] 内没有收到请求的服务器数目。
注意时间区间是个闭区间。
 */
class Solution2747 {
    public static void main(String[] args) {
        int n = 3;
        int[][] logs = new int[][]{{1, 3}, {2, 6}, {1, 5}};
        int x = 5;
        int[] queries = new int[]{10, 11};
        new Solution2747().countServers(n, logs, x, queries);
    }

    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs, (a, b) -> a[1] - b[1]); // 按照 time 排序
        Integer[] idx = new Integer[queries.length];
        Arrays.setAll(idx, i -> i);
        Arrays.sort(idx, (i, j) -> queries[i] - queries[j]);
        int[] cnt = new int[n + 1]; // 每个服务器收到了多少个请求
        int notReceives = n; // 没有收到请求的服务器数目
        int left = 0;
        int right = 0;
        for (int qid : idx) {
            int q = queries[qid];
            // 进入窗口
            while (right < logs.length && logs[right][1] <= q) {
                int i = logs[right][0];
                if (cnt[i] == 0) {
                    notReceives--;
                }
                cnt[i]++;
                right++;
            }
            // 离开窗口
            while (left < logs.length && logs[left][1] < q - x) {
                int i = logs[left][0];
                cnt[i]--;
                if (cnt[i] == 0) {
                    notReceives++;
                }
                left++;
            }
            queries[qid] = notReceives;
        }
        return queries;
    }
}
