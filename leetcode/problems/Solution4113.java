package leetcode.problems;

import java.util.Arrays;

/*
4113. 整除和博弈
Alice 和 Bob 正在用一个整数数组 nums 玩游戏。Alice 先手。
每个回合，当前玩家可以取走并移除 最左边的一个元素 ，或者在至少还剩两个元素时，取走并移除 最左边的两个元素。
本回合取走的元素之 和 决定接下来由谁行动：
  如果该总和能被 3 整除，则接下来由另一位玩家行动。
  否则，当前玩家继续行动。
一位玩家的 得分 是其取走的所有元素的值之和。
两位玩家都采用最优策略，各自力求 最大化 自己的得分。
当所有元素都被取走时，游戏结束。
返回 Alice 的得分 减去 Bob 的得分。
 */
class Solution4113 {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 6, 4};
        new Solution4113().maxDifference(nums);
    }

    public long maxDifference(int[] nums) {
        int n = nums.length;
        long f1 = nums[n - 1];
        long f2 = 0;
        for (int i = n - 2; i >= 0; i--) {
            int x = nums[i];
            long f = x % 3 == 0 ? x - f1 : x + f1;
            int s = x + nums[i + 1];
            long res = s % 3 == 0 ? s - f2 : s + f2;
            f = Math.max(f, res);
            f2 = f1;
            f1 = f;
        }
        return f1;
    }

    public long maxDifference2(int[] nums) {
        int n = nums.length;
        long[] f = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int x = nums[i];
            f[i] = x % 3 == 0 ? x - f[i + 1] : x + f[i + 1];
            if (i < n - 1) {
                int s = x + nums[i + 1];
                long res = s % 3 == 0 ? s - f[i + 2] : s + f[i + 2];
                f[i] = Math.max(f[i], res);
            }
        }
        return f[0];
    }

    public long maxDifference1(int[] nums) {
        long[] memo = new long[nums.length];
        Arrays.fill(memo, Long.MIN_VALUE);
        return dfs(0, nums, memo);
    }

    // 返回在剩余元素为 nums[i,n-1] 的情况下，(当前玩家得分 - 对手得分) 的最大值
    private long dfs(int i, int[] nums, long[] memo) {
        if (i == nums.length) {
            return 0;
        }

        if (memo[i] != Long.MIN_VALUE) {
            return memo[i];
        }

        int x = nums[i];
        long res;
        if (x % 3 == 0) {
            res = x - dfs(i + 1, nums, memo); // 下一回合是对手
        } else {
            res = x + dfs(i + 1, nums, memo); // 下一回合还是我
        }

        if (i < nums.length - 1) {
            long s = x + nums[i + 1];
            if (s % 3 == 0) {
                s -= dfs(i + 2, nums, memo); // 下一回合是对手
            } else {
                s += dfs(i + 2, nums, memo); // 下一回合还是我
            }
            res = Math.max(res, s);
        }
        return memo[i] = res;
    }


}
