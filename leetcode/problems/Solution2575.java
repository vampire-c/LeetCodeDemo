package leetcode.problems;

import java.math.BigInteger;
import java.util.Arrays;

/*
给你一个下标从 0 开始的字符串 word ，长度为 n ，由从 0 到 9 的数字组成。另给你一个正整数 m 。

word 的 可整除数组 div  是一个长度为 n 的整数数组，并满足：

如果 word[0,...,i] 所表示的 数值 能被 m 整除，div[i] = 1
否则，div[i] = 0
返回 word 的可整除数组。
 */
class Solution2575 {

    public static void main(String[] args) {
        new Solution2575().divisibilityArray("86217457695827338571", 3);
    }

    public int[] divisibilityArray(String word, int m) {
        int l = word.length();
        int[] ans = new int[l];
        long mod = 0;
        for (int i = 0; i < l; i++) {
            mod = (mod * 10 + (word.charAt(i) - '0')) % m;
            if (mod == 0) {
                ans[i] = 1;
            }
        }
        return ans;
    }
    public int[] divisibilityArray1(String word, int m) {
        int l = word.length();
        int[] ans = new int[l];
        Arrays.fill(ans, 0);
        for (int i = 1; i <= l; i++) {
            String substring = word.substring(0, i);
            BigInteger value = new BigInteger(substring);
            if (value.mod(BigInteger.valueOf(m)).equals(BigInteger.ZERO)) {
                ans[i - 1] = 1;
            }
        }
        return ans;
    }
}