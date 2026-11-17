package leetcode.problems;

/*
2235. 两整数相加
给你两个整数 num1 和 num2，返回这两个整数的和。
 */
class Solution2235 {
    public static void main(String[] args) {
        int num1 = 12;
        int num2 = 5;
        int sum = new Solution2235().sum(num1, num2);
        System.out.println(sum);
    }


    public int sum(int num1, int num2) {
        return num1 + num2;
    }
}
