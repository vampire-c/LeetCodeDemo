package leetcode.math;

import java.util.Map;

/*
Q2. 找出中枢整数
给你一个正整数 n ，找出满足下述条件的 中枢整数 x ：
  1 和 x 之间的所有元素之和等于 x 和 n 之间所有元素之和。
返回中枢整数 x 。如果不存在中枢整数，则返回 -1 。题目保证对于给定的输入，至多存在一个中枢整数。
 */
class Solution1Q2 {

    public static void main(String[] args) {
        int n = 8;
        new Solution1Q2().pivotInteger(n);
    }

    Map<Integer, Integer> m = Map.of(1, 1, 5, 6, 49, 35, 288, 204);

    public int pivotInteger(int n) {
        return m.getOrDefault(n, -1);
    }

    public int pivotInteger3(int n) {
        int m = n * (n + 1) / 2;
        int x = (int) Math.sqrt(m);
        return x * x == m ? x : -1;
    }

    public int pivotInteger2(int n) {
        if (n == 1) {
            return 1;
        }
        int rightSum = (1 + n) * n / 2;
        int leftSum = 1;
        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                rightSum -= 1;
                continue;
            }
            leftSum += i;
            if (leftSum == rightSum) {
                return i;
            }
            rightSum -= i;

        }
        return -1;
    }

    public int pivotInteger1(int n) {
        if (n > 1) {
            for (int i = 1; i <= n; i++) {
                if ((1 + i) * i / 2 == (i + n) * (n + 1 - i) / 2) {
                    return i;
                }
            }
        } else if (n == 1) {
            return 1;
        }
        return -1;
    }
}
