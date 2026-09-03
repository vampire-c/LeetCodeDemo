package leetcode.problems;

/*
给你一个整数数组 nums 。
在一步操作中，你可以选择任意两个 不同 的下标 i 和 j 并交换 nums[i] 和 nums[j] 。
返回将所有 0 移动到数组末尾所需的 最少 操作次数。
 */
class Solution3936 {
    public static void main(String[] args) {
        int[] nums = new int[]{0, 1, 0, 3, 12};
        new Solution3936().minimumSwaps1(nums);
    }

    public int minimumSwaps(int[] nums) {
        int ans = 0;
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            if (nums[left] != 0) {
                left++;
            } else if (nums[right] == 0) {
                right--;
            } else {
                // 交换nums[left]和nums[right]
                ans++;
                left++;
                right--;
            }
        }
        return ans;
    }

    public int minimumSwaps1(int[] nums) {
        int cnt = 0;
        for (int num : nums) {
            if (num != 0) {
                cnt++;
            }
        }
        int ans = 0;
        for (int i = 0; i < cnt; i++) {
            if (nums[i] == 0) {
                ans++;
            }
        }
        return ans;
    }
}
