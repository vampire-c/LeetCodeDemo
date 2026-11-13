package leetcode.problems;

import java.util.PriorityQueue;

/*
1882. 使用服务器处理任务
给你两个 下标从 0 开始 的整数数组 servers 和 tasks ，长度分别为 n 和 m 。
servers[i] 是第 i 台服务器的 权重 ，而 tasks[j] 是处理第 j 项任务 所需要的时间（单位：秒）。
你正在运行一个仿真系统，在处理完所有任务后，该系统将会关闭。每台服务器只能同时处理一项任务。
第 0 项任务在第 0 秒可以开始处理，相应地，第 j 项任务在第 j 秒可以开始处理。
处理第 j 项任务时，你需要为它分配一台 权重最小 的空闲服务器。如果存在多台相同权重的空闲服务器，请选择 下标最小 的服务器。
如果一台空闲服务器在第 t 秒分配到第 j 项任务，那么在 t + tasks[j] 时它将恢复空闲状态。
如果没有空闲服务器，则必须等待，直到出现一台空闲服务器，并 尽可能早 地处理剩余任务。
如果有多项任务等待分配，则按照 下标递增 的顺序完成分配。
如果同一时刻存在多台空闲服务器，可以同时将多项任务分别分配给它们。
构建长度为 m 的答案数组 ans ，其中 ans[j] 是第 j 项任务分配的服务器的下标。
返回答案数组 ans 。
 */
class Solution1882 {
    public static void main(String[] args) {
        int[] servers = new int[]{3, 3, 2};
        int[] tasks = new int[]{1, 2, 3, 2, 1, 2};
        new Solution1882().assignTasks(servers, tasks);
    }

    public int[] assignTasks(int[] servers, int[] tasks) {
        // 初始化空闲服务器堆,保存(服务器权重,服务器下标)
        PriorityQueue<int[]> idle = new PriorityQueue<>((a, b) ->
                a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]
        );
        for (int i = 0; i < servers.length; i++) {
            idle.offer(new int[]{servers[i], i});
        }

        // 繁忙服务器,保存(服务器完成任务的时刻,服务器下标)
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        long now = 0; // 当前时刻

        // 依次处理每个任务
        for (int i = 0; i < tasks.length; i++) {
            now = Math.max(now, i);
            release(busy, idle, servers, now);
            if (idle.isEmpty()) {
                now = busy.peek()[0]; // 跳到 busy 的堆项时刻,从而保证我们有空闲服务器
                release(busy, idle, servers, now);
            }
            int[] p = idle.poll();
            busy.offer(new long[]{now + tasks[i], p[1]});
            tasks[i] = p[1]; // 答案记录在 task 中
        }
        return tasks;
    }

    // 把已经完成任务的服务器从 busy 移到 idle
    private void release(PriorityQueue<long[]> busy, PriorityQueue<int[]> idle, int[] servers, long now) {
        while (!busy.isEmpty() && busy.peek()[0] <= now) {
            int i = (int) busy.poll()[1];
            idle.offer(new int[]{servers[i], i});
        }
    }
}
