package leetcode.problems;

/*
3105. 最长的严格递增或递减子数组
给你一个整数数组 nums 。
返回数组 nums 中 严格递增 或 严格递减 的最长非空子数组的长度。
 */
class Solution3105 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 4, 3, 2};
        new Solution3105().longestMonotonicSubarray(nums);
    }

    public int longestMonotonicSubarray_(int[] nums) {
        int n = nums.length;
        int ans = 1;
        int i = 0;
        while (i < n - 1) {
            if (nums[i] == nums[i + 1]) {
                i++; // 两个元素相等,向后移动一位
                continue;
            }
            int start = i; // 记左端点
            boolean isIncreasing = nums[i] < nums[i + 1]; // 确认方向,是否为上坡
            int cur = i + 2; // 前两个元素已确认方向
            while (cur < n) {
                if (nums[cur] == nums[cur - 1]) { // 和上一个元素相等,跳过
                    break;
                }
                boolean stepUp = nums[cur] > nums[cur - 1]; //
                if (stepUp != isIncreasing) {
                    break;
                }
                cur++;
            }
            ans = Math.max(ans, cur - start);
            i = cur - 1;
        }
        return ans;
    }

    public int longestMonotonicSubarray(int[] nums) {
        int ans = 1;
        int i = 0;
        int n = nums.length;
        while (i < n - 1) {
            if (nums[i + 1] == nums[i]) {
                i++; // 两个元素相等,向后移动一位
                continue;
            }
            int start = i; // 记左端点
            boolean inc = nums[i] < nums[i + 1]; // 确认方向,是否为上坡
            i += 2; // 前两个元素已确认方向
            while (i < n && nums[i] != nums[i - 1] && (nums[i] > nums[i - 1]) == inc) {
                i++; // 同方向则继续右扩
            }
            ans = Math.max(ans, i - start); // 长度 i-j
            i--; // 回退一格,衔接下一格
        }
        return ans;
    }

    public int longestMonotonicSubarray1(int[] nums) {
        int cnt1 = 1;
        int cnt2 = 1;
        int ans = 1;
        int n = nums.length;
        for (int i = 1; i < n; i++) {
            if (nums[i] <= nums[i - 1]) {
                ans = Math.max(ans, cnt1);
                cnt1 = 1;
            } else {
                cnt1++;
            }
            if (nums[i] >= nums[i - 1]) {
                ans = Math.max(ans, cnt2);
                cnt2 = 1;
            } else {
                cnt2++;
            }
        }
        ans = Math.max(ans, Math.max(cnt1, cnt2));
        return ans;
    }
}
