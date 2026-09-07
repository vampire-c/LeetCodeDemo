package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
给你一个正整数数组 nums ，请你返回一个数组 answer ，你需要将 nums 中每个整数进行数位分割后，按照 nums 中出现的 相同顺序 放入答案数组中。
对一个整数进行数位分割，指的是将整数各个数位按原本出现的顺序排列成数组。
比方说，整数 10921 ，分割它的各个数位得到 [1,0,9,2,1] 。
 */
class Solution2553 {
    public static void main(String[] args) {
        int[] nums = new int[]{13, 25, 83, 77};
        new Solution2553().separateDigits(nums);
    }

    public int[] separateDigits(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int i = nums.length - 1; i >= 0; i--) {
            int num = nums[i];
            while (num > 0) {
                list.add(num % 10);
                num /= 10;
            }
        }
        int[] res = new int[list.size()];
        for (int i = list.size() - 1, j = 0; i >= 0; i--, j++) {
            res[j] = list.get(i);
        }
        return res;
    }

    public int[] separateDigits1(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int i = nums.length - 1; i >= 0; i--) {
            int num = nums[i];
            while (num > 0) {
                list.add(num % 10);
                num /= 10;
            }
        }
        int[] res = new int[list.size()];
        for (int i = list.size() - 1, j = 0; i >= 0; i--, j++) {
            res[j] = list.get(i);
        }
        return res;
    }
}
