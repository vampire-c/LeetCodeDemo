package leetcode.problems;

import java.util.HashMap;
import java.util.Map;

/*
4066. 至多一次替换后的最大相邻相等元素对数
给你一个 下标从 1 开始 的整数数组 nums。
你可以选择两个 不同 的值 x 和 y，并 最多 执行一次以下操作：
将 nums 中所有值为 x 的元素替换为 y。
返回执行操作后，相邻且相等的元素对数量的 最大值 。
 */
class Solution4066 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 2};
        new Solution4066().maxEqualAdjacentPairs(nums);
    }

    public int maxEqualAdjacentPairs(int[] nums) {
        int base = 0;
        Map<Long, Integer> cnt = new HashMap<>();
        int maxCnt = 0;

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i - 1];
            int y = nums[1];
            if (x == y) {
                base++;
            } else {
                // 把 (x,y) 和 (y,x) 都统一为 (x,y)
                if (x > y) {
                    int tmp = x; // 交换 x 和 y
                    x = y;
                    y = tmp;
                }
                // 统计相邻且不相等的数对个数
                long key = (long) 2e9 * x + y; // 两个 int 合并为一个 long
                int c = cnt.merge(key, 1, Integer::sum); // c = ++cnt[key]
                maxCnt = Math.max(maxCnt, c);
            }
        }
        return base + maxCnt;
    }
}
