package leetcode.problems;

import java.util.*;

/*
给你一个整数数组 nums。
如果满足 nums[i] == nums[j] == nums[k]，且 (i, j, k) 是 3 个 不同 下标，那么三元组 (i, j, k) 被称为 有效三元组 。
有效三元组 的 距离 被定义为 abs(i - j) + abs(j - k) + abs(k - i)，其中 abs(x) 表示 x 的 绝对值 。
返回一个整数，表示 有效三元组 的 最小 可能距离。如果不存在 有效三元组 ，返回 -1。
 */
class Solution3740 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 1, 1, 3};
        new Solution3740().minimumDistance(nums);
    }

    public int minimumDistance(int[] nums) {
        int n = nums.length;
        int[] last1 = new int[n + 1];
        int[] last2 = new int[n + 1];
        Arrays.fill(last1, -n);
        Arrays.fill(last2, -n);
        int ans = n;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            ans = Math.min(ans, i - last2[x]);
            last2[x] = last1[x];
            last1[x] = i;
        }
        return ans == n ? -1 : ans * 2;
    }

    public int minimumDistance1(int[] nums) {
        Map<Integer, List<Integer>> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.computeIfAbsent(nums[i], _ -> new ArrayList<>()).add(i);
        }
        int ans = Integer.MAX_VALUE;
        for (List<Integer> list : pos.values()) {
            for (int i = 2; i < list.size(); i++) {
                ans = Math.min(ans, (list.get(i) - list.get(i - 2)) * 2);
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
