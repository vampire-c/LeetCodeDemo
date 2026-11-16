package leetcode.problems;

/*
4107. 统计有效后缀排序的数量 I
给你两个长度均为 n 的整数数组 nums 和 target。
对于每个下标 i，考虑将原数组的 后缀 nums[i..n - 1] 按 非递增顺序 排序。
返回使排序后的数组等于 target 的下标 i 的数量。
数组的 后缀 是从任意下标开始并延伸至数组末尾的 子数组。
 */
class Solution4107 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        int[] target = new int[]{3, 2, 1};
        new Solution4107().countSuffix(nums, target);
    }

    public int countSuffix(int[] nums, int[] target) {
        int n = nums.length;
        int mx = 0;
        for (int num : nums) {
            mx = Math.max(mx, num);
        }
        for (int num : target) {
            mx = Math.max(mx, num);
        }

        int[] diff = new int[mx + 1];
        for (int i = 0; i < n; i++) {
            diff[nums[i]]++;
            diff[target[i]]--;
        }
        for (int d : diff) {
            if (d != 0) {
                return 0;
            }
        }

        int maxI = n - 1;
        for (int i = 0; i < n; i++) {
            if (nums[i] != target[i]) {
                maxI = i;
                break;
            }
        }

        int minI = 0;
        for (int i = n - 1; i > 0; i--) {
            if (target[i - 1] < target[i]) {
                minI = i;
                break;
            }
        }

        return Math.max(maxI - minI + 1, 0);
    }
}
