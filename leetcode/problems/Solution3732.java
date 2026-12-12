package leetcode.problems;

/*
3732. 一次替换后的三元素最大乘积
 */
class Solution3732 {
    public static void main(String[] args) {
        int[] nums = new int[]{-5, 7, 0};
        long l = new Solution3732().maxProduct(nums);
        System.out.println(l);
    }

    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for (int num : nums) {
            num = Math.abs(num);
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }
        return 100000L * max1 * max2;
    }
}
