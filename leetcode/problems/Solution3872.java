package leetcode.problems;

/*
3872. 替换最多一个元素后的最长等差子数组
给你一个整数数组 nums。
如果子数组中相邻元素的差值是一个常数，那么这个子数组被称为 等差子数组。
你可以将 nums 中的 最多 一个元素替换为任意一个 整数。然后，从 nums 中选择一个等差子数组。
返回一个整数，该整数表示你可以选择的 最长 等差子数组的长度。
子数组 是数组中一段连续的元素序列。
 */
class Solution3872 {
    public static void main(String[] args) {
        int[] nums = new int[]{9, 7, 5, 10, 1};
        new Solution3872().longestArithmetic(nums);
    }

    public int longestArithmetic(int[] nums) {
        int ans = 0;
        int n = nums.length;
        int i = 1;
        while (true) {
            // 枚举 i-1 和 i 作为等差子数组的前两项，且我们不改 nums[i-1] 和 nums[i]
            int start = i - 1;
            int d = nums[i] - nums[i - 1];

            // 往右移动，直到 nums[i] 不满足等差
            i++;
            while (i < n && nums[i] - nums[i - 1] == d) {
                i++;
            }

            // 现在 [start, i-1] 是等差子数组
            // 要想让子数组更长，要么改 nums[start-1]，要么改 nums[i]

            // 改 nums[start-1]
            if (start >= 2 && nums[start] - nums[start - 2] == d * 2) { // 可以和 nums[start-2] 连起来
                ans = Math.max(ans, i - start + 2); // 等差子数组 [start-2, i-1]
                // 继续往左延长的情况等同于上一段继续往右延长，无需重复计算
            } else { // 子数组左端点最远只能到 max(start-1,0)
                ans = Math.max(ans, i - Math.max(start - 1, 0)); // 等差子数组 [max(start-1,0), i-1]
            }

            if (i == n) {
                return ans;
            }

            // 改 nums[i]
            if (i < n - 1 && nums[i + 1] - nums[i - 1] == d * 2) { // 可以和 nums[i+1] 连起来
                // 继续往右延长
                int j = i + 2;
                while (j < n && nums[j] - nums[j - 1] == d) {
                    j++;
                }
                ans = Math.max(ans, j - start); // 等差子数组 [start, j-1]
            } else { // 子数组右端点最远只能到 i
                ans = Math.max(ans, i - start + 1); // 等差子数组 [start, i]
            }
        }

    }

    public int longestArithmetic1(int[] nums) {
        int[] pre = calc(nums);
        int ans = 0;
        for (int num : pre) {
            ans = Math.max(ans, num);
        }
        ans++;

        int n = nums.length;
        if (ans >= n) {
            // 整个数组是等差的，或者修改端点元素后是等差的
            return n;
        }

        reverse(nums);
        int[] suf = calc(nums);
        reverse(suf);
        reverse(nums);
        // 注意 max(pre) == max(suf)，无需重复计算

        for (int i = 1; i < n - 1; i++) {
            // 把 nums[i] 改成 d2 / 2
            int d2 = nums[i + 1] - nums[i - 1];
            if (d2 % 2 != 0) {
                // d2 / 2 必须是整数
                continue;
            }

            boolean okLeft = i > 1 && nums[i - 1] - nums[i - 2] == d2 / 2;
            boolean okRight = i + 2 < n && nums[i + 2] - nums[i + 1] == d2 / 2;

            if (okLeft && okRight) {
                ans = Math.max(ans, pre[i - 1] + 1 + suf[i + 1]);
            } else if (okLeft) {
                ans = Math.max(ans, pre[i - 1] + 2);
            } else if (okRight) {
                ans = Math.max(ans, suf[i + 1] + 2);
            }
        }
        return ans;
    }

    private int[] calc(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        pre[0] = 1;
        pre[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i - 2] + nums[i] == nums[i - 1] * 2) {
                // 三个数等差
                pre[i] = pre[i - 1] + 1;
            } else {
                pre[i] = 2;
            }
        }
        return pre;
    }

    private void reverse(int[] nums) {
        for (int i = 0, j = nums.length - 1; i < j; i++, j--) {
            int tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
        }
    }

}
