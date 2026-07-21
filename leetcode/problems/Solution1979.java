package leetcode.problems;


import java.util.Arrays;

class Solution1979 {
    public static void main(String[] args) {
        new Solution1979().findGCD(new int[]{5, 6, 9, 10});
    }

    public int findGCD(int[] nums) {
        Arrays.sort(nums);
        return gcd(nums[0], nums[nums.length - 1]);
    }

    private int gcd(int a, int b) {
        while (a != 0) {
            int tmp = a;
            a = b % a;
            b = tmp;
        }
        return b;
    }
}
