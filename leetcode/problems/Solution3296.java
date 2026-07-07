package leetcode.problems;

import java.util.Comparator;
import java.util.PriorityQueue;

/*
给你一个整数 mountainHeight 表示山的高度。

同时给你一个整数数组 workerTimes，表示工人们的工作时间（单位：秒）。

工人们需要 同时 进行工作以 降低 山的高度。对于工人 i :

山的高度降低 1，需要 workerTimes[i] 秒。
山的高度降低 2，需要 workerTimes[i] * 2 秒。
...
山的高度降低 x，需要 workerTimes[i] * x 秒。
工人 i 所花费的总时间是所有 x 单位所需时间的总和。由于所有工人同时操作，所需的总时间是任何工人花费的 最大 时间。

返回一个整数，表示工人们使山的高度降低到 0 所需的 最少 秒数。
 */
class Solution3296 {

    static void main(String[] args) {
        new Solution3296().minNumberOfSeconds(4, new int[]{2, 1, 1});
    }


    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        for (int t : workerTimes) {
            pq.offer(new long[]{t, t, t});
        }
        long ans = 0;
        while (mountainHeight-- > 0) {
            long[] top = pq.poll();
            long total = top[0], cur = top[1], base = top[2];
            ans = total;
            pq.offer(new long[]{total + cur + base, cur + base, base});
        }
        return ans;
    }
}