package leetcode.problems;

/*
4140. 统计数位和相等且满足下标间距的数对
给你一个长度为 n 的整数数组 nums 和一个整数 d。
如果下标对 (i, j) 满足以下条件，则称它是 有效 下标对：
  0 <= i < j < n
  j - i >= d
  nums[i] 和 nums[j] 的数位和相等。
返回有效下标对的 数量。
 */
class Solution4140 {
    public static void main(String[] args) {
        int[] nums = new int[]{12, 21, 30, 3};
        int d = 1;
        new Solution4140().countPairs(nums, d);
    }

    public long countPairs(int[] nums, int d) {
        // Map<Integer, Integer> cnt = new HashMap<>(); // 改成数组更快
        int[] cnt = new int[82];
        long ans = 0;
        for (int j = 0; j < nums.length; j++) {
            int s = 0;
            for (int x = nums[j]; x > 0; x /= 10) {
                s += x % 10;
            }
            if (j >= d) {
                cnt[nums[j - d]]++;
                // 此时 cnt 包含 [0, j-d] 中的所有数位和
                ans += cnt[s];
            }
            nums[j] = s; // 保存数位和，避免重复计算
        }
        return ans;
    }
}
