package leetcode.problems;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/*
1606. 找到处理最多请求的服务器
你有 k 个服务器，编号为 0 到 k-1 ，它们可以同时处理多个请求组。每个服务器有无穷的计算能力但是 不能同时处理超过一个请求 。请求分配到服务器的规则如下：

第 i （序号从 0 开始）个请求到达。
如果所有服务器都已被占据，那么该请求被舍弃（完全不处理）。
如果第 (i % k) 个服务器空闲，那么对应服务器会处理该请求。
否则，将请求安排给下一个空闲的服务器（服务器构成一个环，必要的话可能从第 0 个服务器开始继续找下一个空闲的服务器）。比方说，如果第 i 个服务器在忙，那么会查看第 (i+1) 个服务器，第 (i+2) 个服务器等等。
给你一个 严格递增 的正整数数组 arrival ，表示第 i 个任务的到达时间，和另一个数组 load ，其中 load[i] 表示第 i 个请求的工作量（也就是服务器完成它所需要的时间）。你的任务是找到 最繁忙的服务器 。最繁忙定义为一个服务器处理的请求数是所有服务器里最多的。

请你返回包含所有 最繁忙服务器 序号的列表，你可以以任意顺序返回这个列表。
 */
class Solution1606 {
    public static void main(String[] args) {
        int k = 3;
        // int[] arrival = new int[]{1, 2, 3, 4, 5};
        // int[] load = new int[]{5, 2, 3, 3, 3};

        int[] arrival = new int[]{1, 2, 3, 4, 8, 9, 10};
        int[] load = new int[]{5, 2, 10, 3, 1, 2, 2};

        // int[] arrival = new int[]{2,6,7,8};
        // int[] load = new int[]{1,3,1,4};
        new Solution1606().busiestServers(k, arrival, load);
    }


    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        List<Integer> ans = new ArrayList<>();
        int n = arrival.length;
        if (k >= n) {
            // 服务器数量大于等于任务数量,前 n 台服务器恰好都使用一次
            for (int i = 0; i < n; i++) {
                ans.add(i);
            }
            return ans;
        }

        // 初始化空闲服务器堆,保存空闲服务器的虚拟编号
        PriorityQueue<Integer> idle = new PriorityQueue<>();
        for (int i = 0; i < k; i++) {
            idle.offer(i);
        }

        // 繁忙服务器堆,保存 (服务器完成请求的时刻,服务器编号)
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int[] cnt = new int[k]; // cnt[i] 统计服务器 i 处理的请求数
        int maxCnt = 0;
        for (int i = 0; i < n; i++) {
            while (!busy.isEmpty() && busy.peek()[0] <= arrival[i]) {
                int j = busy.poll()[1];
                // 把服务器 j 在 [i,i+k) 中的同余值 virtual 作为该服务器的虚拟编号
                int virtual = i + (j - i % k + k) % k; // +k 保证取模结果非负
                idle.offer(virtual);
            }

            // 没有空闲服务器，舍弃该请求
            if (idle.isEmpty()) {
                continue;
            }
            int j = idle.poll() % k;
            busy.offer(new int[]{arrival[i] + load[i], j});

            cnt[j]++;
            if (cnt[j] > maxCnt) { // j 是最繁忙的服务器
                maxCnt = cnt[j];
                ans.clear();
                ans.add(j);
            } else if (cnt[j] == maxCnt) { // j 是最繁忙的服务器之一
                ans.add(j);
            }
        }
        return ans;
    }

    // 超时
    public List<Integer> busiestServers0(int k, int[] arrival, int[] load) {
        List<Integer> ans = new ArrayList<>();
        int[] servers = new int[k];
        int[] count = new int[k];
        int time = arrival[arrival.length - 1];
        for (int t = 0, i = 0; t < time; t++) {
            if (t == arrival[i] - 1) {
                int sIdD = i % k;
                int sId = sIdD;
                boolean flag = false;
                while (sId < k) {
                    if (flag && sId == sIdD) {
                        break;
                    }
                    if (servers[sId] == 0) {
                        servers[sId] = load[i];
                        count[sId]++;
                        break;
                    } else if (sId == k - 1) {
                        sId = 0;
                        flag = true;
                    } else {
                        sId++;
                    }

                }
                i++;
            }
            for (int j = 0; j < servers.length; j++) {
                if (servers[j] > 0) {
                    servers[j]--;
                }
            }

        }
        int max = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] == max) {
                ans.add(i);
            } else if (count[i] > max) {
                max = count[i];
                ans.clear();
                ans.add(i);
            }
        }
        return ans;
    }
}
