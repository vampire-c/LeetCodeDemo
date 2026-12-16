package leetcode.problems;

/*
3738. 替换至多一个元素后最长非递减子数组
给你一个整数数组 nums。
你被允许 最多 将数组中的一个元素替换为任何其他整数值。
返回在执行至多一次替换后，可以获得的 最长非递减子数组 的长度。
子数组 是数组中的一段连续的元素序列。
如果数组中的每个元素都大于或等于其前一个元素（如果存在），则称该数组为 非递减 的。
 */
class Solution3738 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 1, 2};
        new Solution3738().longestSubarray(nums);
    }

    public int longestSubarray(int[] nums) {
        int pre0 = 0;
        int f0 = 1;
        int f1 = 1;
        int ans = 1; // 以 nums[0] 结尾的子数组长度
        for (int i = 1; i < nums.length; i++) {
            int tmp = f0;
            if (nums[i - 1] <= nums[i]) {
                f0++;
                f1++;
            } else {
                f0 = 1;
                f1 = 0; // 清除旧数据
            }

            if (i >= 2 && nums[i - 2] <= nums[i]) {
                f1 = Math.max(f1, pre0 + 2);
            } else {
                f1 = Math.max(f1, 2);
            }

            ans = Math.max(ans, Math.max(tmp + 1, f1));
            pre0 = tmp;
        }
        return ans;
    }

    public int longestSubarray3(int[] nums) {
        int n = nums.length;
        int[][] f = new int[n][2];
        f[0][0] = f[0][1] = 1;

        int ans = 1; // 以 nums[0] 结尾的子数组长度
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                f[i][0] = f[i - 1][0] + 1;
                f[i][1] = f[i - 1][1] + 1;
            } else {
                f[i][0] = 1;
                // 不需要写 f[i][1] = 1，因为下面算出来的值至少是 2
            }

            if (i > 2 && nums[i - 2] <= nums[i]) {
                f[i][1] = Math.max(f[i][1], f[i - 2][0] + 2);
            } else {
                f[i][1] = Math.max(f[i][1], 2);
            }

            ans = Math.max(ans, Math.max(f[i - 1][0] + 1, f[i][1]));
        }
        return ans;
    }

    public int longestSubarray2(int[] nums) {
        int n = nums.length;
        int preStart = 0;
        int ans = 0;
        for (int i = 0; i < n; ) {
            int start = i;
            i++;
            while (i < n && nums[i - 1] <= nums[i]) {
                i++;
            }

            // 当前非递减段为 [start, i-1]
            // 上一非递减段为 [preStart, start-1]
            // 如果上一段的倒数第二个数 <= 当前这段的第一个数，
            // 或者上一段的倒数第一个数 <= 当前这段的第二个数，那么这两段可以拼起来
            if (i - start > 1 && start - preStart > 1 &&
                    (nums[start - 2] <= nums[start] || nums[start - 1] <= nums[start + 1])) {
                ans = Math.max(ans, i - preStart);
            } else {
                // 否则，当前这段通过修改 nums[start-1] 或者 nums[i]，可以让长度再加一（但不能超过 n）
                ans = Math.max(ans, Math.min(i - start + 1, n));
            }
            preStart = start;
        }
        return ans;
    }

    public int longestSubarray1(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return 1;
        }

        int[] suf = new int[n];
        suf[n - 1] = 1;
        int ans = 2;
        for (int i = n - 2; i > 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suf[i] = suf[i + 1] + 1;
                ans = Math.max(ans, suf[i] + 1);
            } else {
                suf[i] = 1;
            }
        }

        int pre = 1;
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, pre + 1 + suf[i + 1]);
            }
            if (nums[i - 1] <= nums[i]) {
                pre++;
                ans = Math.max(ans, pre + 1);
            } else {
                pre = 1;
            }
        }
        return ans;
    }
}
