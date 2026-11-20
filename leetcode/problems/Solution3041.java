package leetcode.problems;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/*
3041. 修改数组后最大化数组中的连续元素数目
给你一个下标从 0 开始只包含 正 整数的数组 nums 。
一开始，你可以将数组中 任意数量 元素增加 至多 1 。
修改后，你可以从最终数组中选择 一个或者更多 元素，并确保这些元素升序排序后是 连续 的。
比方说，[3, 4, 5] 是连续的，但是 [3, 4, 6] 和 [1, 1, 2, 3] 不是连续的。
请你返回 最多 可以选出的元素数目。
 */
class Solution3041 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 1, 5, 1, 1};
        new Solution3041().maxSelectedElements(nums);
    }

    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        int f0 = 0; // f[x-1]
        int f1 = 0; // f[x]
        int f2 = 0; // f[x+1]
        int pre = 0; // pre 初始值随意，不影响计算
        int ans = 0;
        for (int x : nums) {
            if (x == pre + 1) {
                // 类似 70. 爬楼梯 的空间优化
                f0 = f1;
                f1 = f2;
            } else if (x == pre + 2) {
                f0 = f2;
                f1 = 0;
            } else if (x > pre + 2) {
                f0 = 0;
                f1 = 0;
            }

            f2 = f1 + 1;
            f1 = f0 + 1;
            ans = Math.max(ans, Math.max(f1, f2));
            pre = x;
        }
        return ans;
    }

    public int maxSelectedElements1(int[] nums) {
        Arrays.sort(nums);
        Map<Integer, Integer> f = new HashMap<>();
        for (int x : nums) {
            f.put(x + 1, f.getOrDefault(x, 0) + 1);
            f.put(x, f.getOrDefault(x - 1, 0) + 1);
        }
        return Collections.max(f.values());
    }
}
