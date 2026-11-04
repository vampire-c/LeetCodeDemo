package leetcode.problems;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/*
3505. 使 K 个子数组内元素相等的最少操作数
给你一个整数数组 nums 和两个整数 x 和 k。你可以执行以下操作任意次（包括零次）：
 将 nums 中的任意一个元素加 1 或减 1。
返回为了使 nums 中 至少 包含 k 个长度 恰好 为 x 的不重叠子数组（每个子数组中的所有元素都相等）所需要的 最少 操作数。
子数组 是数组中连续、非空的一段元素。
 */
class Solution3505 {
    public static void main(String[] args) {
        new Solution3505();
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        long[] dis = medianSlidingWindow(nums, x);
        long[] f = new long[n + 1];
        long[] g = new long[n + 1];
        for (int i = 1; i <= k; i++) {
            g[i * x - 1] = Long.MAX_VALUE;
            for (int j = i * x; j <= n - (k - i) * x; j++) {
                g[j] = Math.min(g[j - 1], f[j - x] + dis[j - x]);
            }
            long[] tmp = f;
            f = g;
            g = tmp;
        }
        return f[n];
    }

    public long minOperations1(int[] nums, int x, int k) {
        int n = nums.length;
        long[] dis = medianSlidingWindow(nums, x);
        long[][] f = new long[k + 1][n + 1];
        for (int i = 1; i <= k; i++) {
            f[i][i * x - 1] = Long.MAX_VALUE;
            for (int j = i * x; j <= n - (k - i) * x; j++) { // 左右留出足够空间给其他子数组
                f[i][j] = Math.min(f[i][j - 1], f[i - 1][j - x] + dis[j - x]); // j-x 为子数组左端
            }
        }
        return f[k][n];
    }

    // 滑动窗口中位数
    // 返回 nums 的所有长为 k 的子数组的(到子数组中位数的)距离和
    private long[] medianSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        long[] ans = new long[n - k + 1];
        LazyHeap left = new LazyHeap((a, b) -> Integer.compare(b, a)); // 最大堆
        LazyHeap right = new LazyHeap(Integer::compare);// 最小堆
        for (int i = 0; i < n; i++) {
            // 进入窗口
            int in = nums[i];
            if (left.size() == right.size()) {
                left.push(right.pushPop(in));
            } else {
                right.push(left.pushPop(in));
            }
            int l = i + 1 - k;
            if (l < 0) { // 窗口大小不足 k
                continue;
            }

            // 计算答案
            long v = left.top();
            long s1 = v * left.size() - left.sum();
            long s2 = right.sum() - v * right.size();
            ans[l] = s1 + s2;

            // 离开窗口
            int out = nums[l];
            if (out <= left.top()) {
                left.remove(out);
                if (left.size() < right.size()) {
                    left.push(right.pop()); // 平衡两个堆的大小
                }
            } else {
                right.remove(out);
                if (left.size() > right.size() + 1) {
                    right.push(left.pop());
                }
            }
        }
        return ans;
    }
}


class LazyHeap extends PriorityQueue<Integer> {
    private final Map<Integer, Integer> removeCnt = new HashMap<>(); // 每个元素剩余需要删除的次数
    private int size = 0; // 实际大小
    private long sum = 0; // 堆中元素总和

    public LazyHeap(Comparator<Integer> comparator) {
        super(comparator);
    }

    public int size() {
        return size;
    }

    public long sum() {
        return sum;
    }

    // 删除
    public void remove(int x) {
        removeCnt.merge(x, 1, Integer::sum); // 懒删除
        size--;
        sum -= x;
    }

    // 正式执行删除操作
    private void applyRemove() {
        while (removeCnt.getOrDefault(peek(), 0) > 0) {
            removeCnt.merge(poll(), -1, Integer::sum);
        }
    }

    // 查看堆顶
    public int top() {
        applyRemove();
        return peek();
    }

    // 出栈
    public int pop() {
        applyRemove();
        size--;
        sum -= peek();
        return poll();
    }

    // 入堆
    public void push(int x) {
        int c = removeCnt.getOrDefault(x, 0);
        if (c > 0) {
            removeCnt.put(x, c - 1); // 抵消之前的删除
        } else {
            offer(x);
        }
        size++;
        sum += x;
    }

    // push(x) 然后 pop()
    public int pushPop(int x) {
        applyRemove();
        sum += x;
        offer(x);
        sum -= peek();
        return poll();
    }
}