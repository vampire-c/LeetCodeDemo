package leetcode.problems;

/*
3732. 一次替换后的三元素最大乘积
给你一个整数数组 nums。
你 必须 将数组中的 恰好一个 元素替换为范围 [-105, 105]（包含边界）内的 任意 整数。
在进行这一替换操作后，请确定从修改后的数组中选择 任意三个互不相同的下标 对应的元素所能得到的 最大乘积 。
返回一个整数，表示可以达到的 最大乘积 。
 */
class Solution3732 {
    public static void main(String[] args) {
        int[] nums = new int[]{-5, 7, 0};
        new Solution3732();
    }

    public long maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0;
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
