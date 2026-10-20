package leetcode.problems;

/*
2091. 从数组中移除最大值和最小值
给你一个下标从 0 开始的数组 nums ，数组由若干 互不相同 的整数组成。
 nums 中有一个值最小的元素和一个值最大的元素。分别称为 最小值 和 最大值 。你的目标是从数组中移除这两个元素。
一次 删除 操作定义为从数组的 前面 移除一个元素或从数组的 后面 移除一个元素。
返回将数组中 最小值 和 最大值 都 移除需要的 最小 删除次数。
 */
class Solution2091 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 10, 7, 5, 4, 1, 8, 6};
        new Solution2091().minimumDeletions(nums);
    }

    public int minimumDeletions(int[] nums) {
        int n = nums.length;
        int p = 0;
        int q = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] < nums[p]) {
                p = i;
            } else if (nums[i] > nums[q]) {
                q = i;
            }
        }
        if (p > q) {
            // 保证 p <= q, 方便下面计算
            int tmp = p;
            p = q;
            q = tmp;
        }
        return Math.min(Math.min(q + 1, n - p), p + 1 + n - q);
    }
}
