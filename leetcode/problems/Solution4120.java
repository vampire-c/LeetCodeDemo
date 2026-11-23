package leetcode.problems;

/*
4120. 统计优势元素的数量
给你一个整数数组 nums。
如果 nums 中的某个元素 大于或等于 其相邻元素的平均值，则称它为 优势 元素。
nums[i] 的相邻元素是 nums[i - 1] 和 nums[i + 1]，仅在对应下标存在时计入。
没有相邻元素的单个元素视为 优势 元素。
返回 nums 中 优势 元素的数量。
 */
class Solution4120 {
    public static void main(String[] args) {
        // int[] nums = new int[]{1, 10, 2};
        // int[] nums = new int[]{6, 4, 2};
        int[] nums = new int[]{7};
        new Solution4120().countDominantElements(nums);
    }

    public int countDominantElements(int[] nums) {
        int l = nums.length;
        if (l == 1) {
            return 1;
        }
        int ans = 0;
        if (nums[0] >= nums[1]) {
            ans = 1;
        }
        for (int i = 1; i < l - 1; i++) {
            if (nums[i] * 2 >= nums[i - 1] + nums[i + 1]) {
                ans++;
            }
        }
        if (nums[l - 1] >= nums[l - 2]) {
            ans++;
        }
        return ans;
    }
}
