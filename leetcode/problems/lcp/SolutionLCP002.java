package leetcode.problems.lcp;

/*
LCP 02. 分式化简
有一个同学在学习分式。他需要将一个连分数化成最简分数，你能帮助他吗？
https://assets.leetcode.cn/aliyun-lc-upload/uploads/2019/09/09/fraction_example_1.jpg
连分数是形如上图的分式。在本题中，所有系数都是大于等于0的整数。
输入的cont代表连分数的系数（cont[0]代表上图的a0，以此类推）。1
返回一个长度为2的数组[n, m]，使得连分数的值等于n / m，且n, m最大公约数为1。
 */
class SolutionLCP002 {
    public static void main(String[] args) {
        int[] cont = new int[]{3, 2, 0, 2};
        new SolutionLCP002().fraction(cont);
    }

    public int[] fraction(int[] cont) {
        int n = 0;
        int m = 1;
        for (int i = cont.length - 1; i >= 0; i--) {
            int nextM = m * cont[1] + n;
            n = m;
            m = nextM;
        }
        return new int[]{m, n};
    }

    public int[] fraction1(int[] cont) {
        int[] result = new int[2];
        result[0] = 0;
        result[1] = 1;
        for (int i = cont.length - 1; i >= 0; i--) {
            int num = cont[i];
            result[0] = num * result[1] + result[0];
            if (i != 0) {
                int temp = result[0];
                result[0] = result[1];
                result[1] = temp;
            }
        }
        return result;
    }
}