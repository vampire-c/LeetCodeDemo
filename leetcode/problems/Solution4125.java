package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
4125. 找出镜像例外
给你一个整数数组 nums。
如果将 nums 中某个整数的各位数字反转（忽略反转后的前导零）后，得到的整数不在 nums 中，那么该整数是一个 镜像例外。
返回镜像例外的 值。如果不存在镜像例外，则返回 -1。
题目保证，在 nums 中至多有一个值是镜像异常的，即使该值出现多次。
 */
class Solution4125 {
    public static void main(String[] args) {
        int[] nums = new int[]{19, 18, 18, 18, 91};
        new Solution4125().findMirrorException(nums);
    }

    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int rev = 0;
            for (int i = num; i > 0; i /= 10) {
                rev = rev * 10 + i % 10;
            }
            if (!set.contains(rev)) {
                return num;
            }
        }

        return -1;
    }

}
