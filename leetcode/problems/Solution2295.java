package leetcode.problems;

import java.util.HashMap;
import java.util.Map;

/*
2295. 替换数组中的元素
给你一个下标从 0 开始的数组 nums ，它包含 n 个 互不相同 的正整数。
请你对这个数组执行 m 个操作，在第 i 个操作中，你需要将数字 operations[i][0] 替换成 operations[i][1] 。
题目保证在第 i 个操作中：
operations[i][0] 在 nums 中存在。
operations[i][1] 在 nums 中不存在。
请你返回执行完所有操作后的数组。
 */
class Solution2295 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2};
        int[][] operations = new int[][]{{1, 3}, {2, 1}, {3, 2}};
        new Solution2295().arrayChange(nums, operations);
    }

    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = operations.length - 1; i >= 0; i--) {
            int x = operations[i][0];
            int y = operations[i][1];
            map.put(x, map.getOrDefault(y, y));
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = map.getOrDefault(nums[i], nums[i]);
        }
        return nums;
    }

    public int[] arrayChange1(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            int i = map.remove(oldVal);
            nums[i] = newVal;
            map.put(newVal, i);
        }
        return nums;
    }
}
