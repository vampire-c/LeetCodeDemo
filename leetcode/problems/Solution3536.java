package leetcode.problems;

import java.util.Arrays;

/*
给定一个正整数 n。
返回 任意两位数字 相乘所得的 最大 乘积。
注意：如果某个数字在 n 中出现多次，你可以多次使用该数字。
 */
class Solution3536 {
    public static void main(String[] args) {
        int n = 31;
        new Solution3536().maxProduct(n);
    }

    public int maxProduct(int n) {
        int max1 = 0;
        int max2 = 0;
        while (n > 0) {
            int d = n % 10;
            if (d > max1) {
                max2 = max1;
                max1 = d;
            } else if (d > max2) {
                max2 = d;
            }
            n /= 10;
        }
        return max1 * max2;
    }

    public int maxProduct1(int n) {
        char[] s = String.valueOf(n).toCharArray();
        Arrays.sort(s);
        int m = s.length;
        return (s[m - 1] - '0') * (s[m - 2] - '0');
    }
}
