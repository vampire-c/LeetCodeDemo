package leetcode.problems;

/*
3723. 数位平方和的最大值
给你两个 正 整数 num 和 sum。
如果一个正整数 n 满足以下两个条件，则称其为 好整数 ：
 n 的位数 恰好 为 num。
 n 的各位数字之和 恰好 为 sum。
一个 好整数 n 的 分数 定义为 n 的各位数字的平方和。
返回一个 字符串 ，表示能获得 最大分数 的 好整数 n。如果有多个可能的整数，返回 最大 的那个。如果不存在这样的整数，返回一个空字符串。

 */
class Solution3723 {
    public static void main(String[] args) {
        int num = 2;
        int sum = 3;
        new Solution3723().maxSumOfSquares(num, sum);
    }

    public String maxSumOfSquares(int num, int sum) {
        if (num * 9 < sum) {
            return "";
        }
        StringBuilder ans = new StringBuilder(num).repeat('9', sum / 9);
        if (sum % 9 > 0) {
            ans.append((char) ('0' + sum % 9));
        }
        ans.repeat('0', num - ans.length());
        return ans.toString();
    }
}
