package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
给你一个长度为 n 下标从 0 开始的数组 nums ，数组中的元素为 互不相同 的正整数。
请你返回让 nums 成为递增数组的 最少右移 次数，如果无法得到递增数组，返回 -1 。
一次 右移 指的是同时对所有下标进行操作，将下标为 i 的元素移动到下标 (i + 1) % n 处。
 */
class Solution2855 {
    public static void main(String[] args) {
        // int[] nums = new int[]{3, 4, 5, 1, 2};
        int[] nums = new int[]{63, 51, 65, 87, 6, 17, 32, 14, 42, 46};
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }
        new Solution2855().minimumRightShifts(list);
    }

    public int minimumRightShifts(List<Integer> nums) {
        int len = nums.size();
        if (len <= 1) {
            return 0;
        }
        int cnt = 0;
        int num = 1;
        for (int i = 1; i < len; i++) {
            if (nums.get(i) > nums.get(i - 1)) {
                num += 1;
                continue;
            }
            cnt += 1;
            num = 1;
            if (cnt >= 2) {
                return -1;
            }
        }
        if (cnt == 0) {
            return 0;
        } else if (nums.get(0) < nums.get(len - 1)) {
            return -1;
        }
        return num;
    }

    public int minimumRightShifts1(List<Integer> nums) {
        int ans = 0;
        for (int i = 1; i < nums.size(); i++) {
            if (nums.get(i - 1) < nums.get(i)) {
                continue;
            } else {
                if (nums.get(0) > nums.get(nums.size() - 1)) {
                    ans++;
                    for (int j = i + 1; j < nums.size(); j++) {
                        if (nums.get(j - 1) < nums.get(j)) {
                            ans++;
                        } else {
                            return -1;
                        }
                    }
                    return ans;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }
}
