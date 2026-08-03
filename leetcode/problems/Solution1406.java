package leetcode.problems;


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution1406 {
    public static void main(String[] args) {
        // int[] ints = {1, 2, 3, 4};
        // int[] ints = {1, 2, 3, -9};
        int[] ints = {1, 2, 3, 6};
        new Solution1406().stoneGameIII(ints);
    }


    public String stoneGameIII(int[] stoneValue) {
        final int K = 3;
        int n = stoneValue.length;
        int[] f = new int[n + 1];
        Deque<Integer> q = new ArrayDeque<>();
        q.offerLast(n);
        int sufSum = 0;// stoneValue 的后缀和

        for (int i = n - 1; i >= 0; i--) {
            sufSum += stoneValue[i];
            // 窗口向左滑动
            // 1. 右边出，保证窗口元素下标在 [i+1,i+k] 中
            if (q.peekLast() > i + K) {
                // 离开窗口
                q.pollLast();
            }

            // 2. 计算转移
            f[i] = sufSum - f[q.peekLast()];

            // 3. 左边入，先去掉无用数据，再把 i 入队
            while (!q.isEmpty() && f[q.peekFirst()] >= f[i]) {
                q.pollFirst();
            }
            q.offerFirst(i);
        }
        int diff = f[0] * 2 - sufSum;
        if (diff == 0) {
            return "Tie";
        }
        return diff > 0 ? "Alice" : "Bob";
    }

    public String stoneGameIII4(int[] stoneValue) {
        int sufSum = 0;
        int f1 = 0;
        int f2 = 0;
        int f3 = 0;
        for (int i = stoneValue.length - 1; i >= 0; i--) {
            sufSum += stoneValue[i];
            int newF = sufSum - Math.min(Math.min(f1, f2), f3);
            f3 = f2;
            f2 = f1;
            f1 = newF;
        }
        int diff = f1 - (sufSum - f1);
        if (diff == 0) {
            return "Tie";
        }
        return diff > 0 ? "Alice" : "Bob";
    }

    public String stoneGameIII3(int[] stoneValue) {
        int n = stoneValue.length;
        int[] f = new int[n + 3];
        int sufSum = 0;
        for (int i = n - 1; i >= 0; i--) {
            sufSum += stoneValue[i];
            f[i] = sufSum - Math.min(Math.min(f[i + 1], f[i + 2]), f[i + 3]);
        }
        int diff = f[0] - (sufSum - f[0]);
        if (diff == 0) {
            return "Tie";
        }
        return diff > 0 ? "Alice" : "Bob";
    }

    public String stoneGameIII2(int[] stoneValue) {
        int n = stoneValue.length;
        int[] f = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            f[i] = Integer.MIN_VALUE;
            int sum = 0;
            for (int j = i; j < Math.min(i + 3, n); j++) {
                sum += stoneValue[j];
                f[i] = Math.max(f[i], sum - f[j + 1]);
            }
        }
        int diff = f[0];
        if (diff == 0) {
            return "Tie";
        }
        return diff > 0 ? "Alice" : "Bob";
    }

    public String stoneGameIII1(int[] stoneValue) {
        int n = stoneValue.length;
        int[] memo = new int[n];
        Arrays.fill(memo, Integer.MIN_VALUE);
        int diff = dfs(0, stoneValue, memo);
        if (diff == 0) {
            return "Tie";
        }
        return diff > 0 ? "Alice" : "Bob";
    }

    private int dfs(int i, int[] stoneValue, int[] memo) {
        if (i == stoneValue.length) {
            return 0;
        }

        if (memo[i] != Integer.MIN_VALUE) {
            return memo[i];
        }

        int res = Integer.MIN_VALUE;
        int sum = 0;
        for (int j = i; j < Math.min(i + 3, stoneValue.length); j++) {
            sum += stoneValue[j];
            res = Math.max(res, sum - dfs(j + 1, stoneValue, memo));
        }
        return memo[i] = res;
    }


}
