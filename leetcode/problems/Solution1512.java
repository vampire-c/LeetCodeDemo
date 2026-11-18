package leetcode.problems;

import java.util.HashMap;
import java.util.Map;

/*
1512. 好数对的数目
给你一个整数数组 nums 。
如果一组数字 (i,j) 满足 nums[i] == nums[j] 且 i < j ，就可以认为这是一组 好数对 。
返回好数对的数目。
 */
class Solution1512 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 1, 1, 3};
        new Solution1512().numIdenticalPairs(nums);
    }


    public int numIdenticalPairs1(int[] nums) {
        int ans = 0;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int num : nums) {
            int c = cnt.getOrDefault(num, 0);
            ans += c;
            cnt.put(num, c + 1);
        }
        return ans;
    }

    public int numIdenticalPairs(int[] nums) {
        int ans = 0;
        int[] cnt = new int[101];
        for (int num : nums) {
            ans += cnt[num];
            cnt[num]++;
        }
        return ans;
    }
}
