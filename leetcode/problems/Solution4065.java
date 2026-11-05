package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
4065. 移除不同值重排数组
给你一个整数数组 nums。
初始时，你有一个 空 数组 ans。重复执行以下操作，直到 nums 变为 空 ：
找出当前 nums 中 所有不同 的值。
将当前 nums 中每个 不同 的值各移除一个，并按 升序 将这些值依次添加到 ans 中。
返回数组 ans。
 */
class Solution4065 {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 1, 3, 2, 1, 3};
        new Solution4065().rearrangeArray(nums);
    }

    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }

        int[] cnt = new int[mx + 1];
        List<Integer>[] levels = new ArrayList[n];
        Arrays.setAll(levels, _ -> new ArrayList<>());

        for (int x : nums) {
            int c = cnt[x];
            levels[c].add(x);
            cnt[x]++;
        }

        int[] ans = new int[n];
        int k = 0;
        for (List<Integer> level : levels) {
            level.sort(null);
            for (int x : level) {
                ans[k++] = x;
            }
        }
        return ans;
    }

    public int[] rearrangeArray1(int[] nums) {
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }

        int[] cnt = new int[mx + 1];
        for (int x : nums) {
            cnt[x]++;
        }

        int n = nums.length;
        int[] ans = new int[n];
        int k = 0;
        while (k < n) {
            for (int x = 1; x <= mx; x++) {
                if (cnt[x] > 0) {
                    ans[k++] = x;
                    cnt[x]--;
                }
            }
        }
        return ans;
    }
}
