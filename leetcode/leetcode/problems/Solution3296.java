package leetcode.problems;

import java.util.Comparator;
import java.util.PriorityQueue;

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