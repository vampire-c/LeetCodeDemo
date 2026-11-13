package leetcode.problems;

import java.util.*;

/*
3420. 统计 K 次操作以内得到非递减子数组的数目
给你一个长度为 n 的数组 nums 和一个整数 k 。
对于 nums 中的每一个子数组，你可以对它进行 至多 k 次操作。每次操作中，你可以将子数组中的任意一个元素增加 1 。
注意 ，每个子数组都是独立的，也就是说你对一个子数组的修改不会保留到另一个子数组中。
请你返回最多 k 次操作以内，有多少个子数组可以变成 非递减 的。
如果一个数组中的每一个元素都大于等于前一个元素（如果前一个元素存在），那么我们称这个数组是 非递减 的。
 */
class Solution3420 {
    public static void main(String[] args) {
        int[] nums = new int[]{6, 3, 1, 2, 4, 4};
        int k = 7;
        new Solution3420().countNonDecreasingSubarrays(nums, k);
    }

    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        long ans = 0;
        long cnt = 0;
        int rTree = 0; // rTree 表示窗口最右边那棵树在 q 中的下标
        List<int[]> q = new ArrayList<>(); // (根节点的值,树的大小)
        int r = n - 1;
        for (int l = n - 1; l >= 0; l--) {
            // x 进入窗口
            int x = nums[l];
            int size = 1; // 统计以 x 为根的树的大小
            while (!q.isEmpty() && x >= q.get(q.size() - 1)[0]) {
                // 以 v 为根的树,现在合并到 x 的下面( x 和 v 连一条边)
                int[] tree = q.remove(q.size() - 1);
                int v = tree[0];
                int sz = tree[1];
                size += sz;
                cnt += (long) (x - v) * sz; // 树 v 中的数都变成 x
            }
            q.add(new int[]{x, size});

            // 如果从 q 中弹出树包含 rTree,那么 rTree 现在指向栈顶这棵树
            rTree = Math.min(rTree, q.size() - 1);

            // 操作次数太多,缩小窗口
            while (cnt > k) {
                int[] tree = q.get(rTree); // 最右边的树
                // 操作次数的减少量,等于 nums[r] 所在树的根节点值减去 nums[r]
                cnt -= tree[0] - nums[r];
                r--;
                // nums[r] 离开窗口后,树的大小减一
                tree[1]--;
                if (tree[1] == 0) { // 这棵树是空的
                    rTree++;
                }
            }
            ans += r - l + 1;
        }
        return ans;
    }

    public long countNonDecreasingSubarrays2(int[] nums, int k) {
        int n = nums.length;
        long ans = 0;
        long cnt = 0;
        Deque<int[]> q = new ArrayDeque<>(); // (根节点的值,树的大小)
        int r = n - 1;
        for (int l = n - 1; l >= 0; l--) {
            // x 进入窗口
            int x = nums[l];
            int size = 1; // 统计以 x 为根的树的大小
            while (!q.isEmpty() && x >= q.peekFirst()[0]) {
                // 以 v 为根的树,现在合并到 x 的下面( x 和 v 连一条边)
                int[] tree = q.pollFirst();
                int v = tree[0];
                int sz = tree[1];
                size += sz;
                cnt += (long) (x - v) * sz; // 树 v 中的数都变成 x
            }
            q.addFirst(new int[]{x, size});

            // 操作次数太多,缩小窗口
            while (cnt > k) {
                int[] tree = q.peekLast(); // 最右边的树
                // 操作次数的减少量,等于 nums[r] 所在树的根节点值减去 nums[r]
                cnt -= tree[0] - nums[r];
                r--;
                // nums[r] 离开窗口后,树的大小减一
                tree[1]--;
                if (tree[1] == 0) { // 这棵树是空的
                    q.pollLast();
                }
            }
            ans += r - l + 1;
        }
        return ans;
    }

    public long countNonDecreasingSubarrays1(int[] nums, int k) {
        int n = nums.length;
        List<Integer>[] g = new ArrayList[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        int[] posR = new int[n];
        Arrays.fill(posR, n);
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            while (!st.isEmpty() && x >= nums[st.peek()]) {
                posR[st.pop()] = i;
            }
            // 循环结束后,栈顶就是左侧 > x 的最近元素
            if (!st.isEmpty()) {
                g[st.peek()].add(i);
            }
            st.push(i);
        }

        long ans = 0;
        int cnt = 0;
        int l = 0; // 窗口左端点
        Deque<Integer> q = new ArrayDeque<>(); // 单调队列维护最大值
        for (int r = 0; r < n; r++) { // 窗口右端点
            int x = nums[r];
            // x 进入窗口
            while (!q.isEmpty() && nums[q.peekLast()] <= x) {
                q.pollLast(); // 维护 q 的单调性
            }
            q.addLast(r);

            // 由于队首到队尾单调递减,所以窗口最大值就是队首
            cnt += nums[q.peekFirst()] - x;

            // 操作次数太多,缩小窗口
            while (cnt > k) {
                int out = nums[l]; // 离开窗口的元素
                for (int i : g[l]) {
                    if (i > r) {
                        break;
                    }
                    cnt -= (out - nums[i]) * (Math.min(posR[i], r + 1) - i);
                }
                l++;

                // 队首已经离开窗口
                if (!q.isEmpty() && q.peekFirst() < l) {
                    q.pollFirst();
                }
            }
            ans += r - l + 1;
        }
        return ans;
    }
}
