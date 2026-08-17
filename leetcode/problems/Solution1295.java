package leetcode.problems;

/*
给你一个整数数组 nums，请你返回其中包含 偶数 个数位的数字的个数。
 */
class Solution1295 {
    public static void main(String[] args) {
        int[] ints = new int[]{12, 345, 2, 6, 7896};
        new Solution1295().findNumbers(ints);
    }

    public int findNumbers(int[] nums) {
        int ans = 0;
        for (int num : nums) {
            while (num >= 100) {
                num /= 100;
            }
            if (num >= 10) {
                ans++;
            }
        }
        return ans;
    }

    public int findNumbers1(int[] nums) {
        int ans = 0;
        for (int num : nums) {
            String s = String.valueOf(num);
            if (s.length() % 2 == 0) {
                ans++;
            }
        }
        return ans;
    }
}
