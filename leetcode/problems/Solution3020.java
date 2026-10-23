package leetcode.problems;

import java.util.HashMap;
import java.util.Map;

/*
3020. 子集中元素的最大数量
给你一个 正整数 数组 nums 。
你需要从数组中选出一个满足下述条件的子集：
 你可以将选中的元素放置在一个下标从 0 开始的数组中，并使其遵循以下模式：
 [x, x2, x4, ..., xk/2, xk, xk/2, ..., x4, x2, x]（注意，k 可以是任何 非负 的 2 的幂）。
 例如，[2, 4, 16, 4, 2] 和 [3, 9, 3] 都符合这一模式，而 [2, 4, 8, 4, 2] 则不符合。
返回满足这些条件的子集中，元素数量的 最大值 。
 */
class Solution3020 {
    public static void main(String[] args) {
        int[] nums = new int[]{5, 4, 1, 2, 2};
        new Solution3020().maximumLength(nums);
    }

    public int maximumLength(int[] nums) {
        Map<Long, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge((long) x, 1, Integer::sum);
        }
        Integer cnt1 = cnt.remove(1L);
        int ans = cnt1 != null ? (cnt1 - 1) | 1 : 0;

        for (Long x : cnt.keySet()) {
            int res = 0;
            while (cnt.getOrDefault(x, 0) >= 2) {
                res += 2;
                x *= x;
            }
            ans = Math.max(ans, res + (cnt.containsKey(x) ? 1 : -1));
        }
        return ans;
    }
}
