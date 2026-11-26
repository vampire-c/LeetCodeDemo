package leetcode.problems;

/*
1470. 重新排列数组
给你一个数组 nums ，数组中有 2n 个元素，按 [x1,x2,...,xn,y1,y2,...,yn] 的格式排列。
请你将数组按 [x1,y1,x2,y2,...,xn,yn] 格式重新排列，返回重排后的数组。
 */
class Solution1470 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 5, 1, 3, 4, 7};
        int n = 3;
        new Solution1470().shuffle(nums, n);
    }

    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[nums.length];
        for (int i = 0; i < n; i++) {
            res[i * 2] = nums[i];
            res[i * 2 + 1] = nums[i + n];
        }
        return res;
    }

    public int[] shuffle1(int[] nums, int n) {
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (num < 0) {
                // 已访问
                continue;
            }
            int cur = i;
            while (true) {
                // 元素 num 要填入 nums[nxt]
                int nxt;
                if (cur < n) {
                    nxt = cur * 2;
                } else {
                    nxt = (cur - n) * 2 + 1;
                }
                if (nxt == i) {
                    // 回到起点
                    // 用负数表示访问过
                    nums[i] = -num;
                    break;
                }
                // 把 num 填入 nums[nxt] (用负数表示访问过)
                // 把原来位于nxt的数记位 num
                int tmp = nums[nxt];
                nums[nxt] = -num;
                num = tmp;
                cur = nxt;
            }
        }
        // 复原
        for (int i = 0; i < nums.length; i++) {
            nums[i] = -nums[i];
        }
        return nums;
    }
}
