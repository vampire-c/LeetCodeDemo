package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
4079. 选择质数子集 I
给你两个整数 n 和 s。
考虑所有小于等于 n 的 质数。从中选择一些质数，并满足以下条件：
  所选质数的 总和 小于等于 s。
  所选质数的数量 最多 。
  每个质数 最多只能选择一次 。
返回一个包含所选质数的整数数组，并按 递增 顺序排列。如果存在多个最优选择，返回其中 任意一个 即可。
如果无法选择任何质数，则返回一个 空 数组。
质数 是大于 1 且只有 1 和它本身两个因数的自然数。
 */
class Solution4079 {
    public static void main(String[] args) {
        int n = 7;
        int s = 20;
        new Solution4079().maxPrimes(n, s);
    }

    private static final int MX = 100_0001;
    private static final boolean[] isPrime = new boolean[MX];
    private static final List<Integer> primes = new ArrayList<>();
    private static final List<Long> sum = new ArrayList<>();
    private static boolean initialized = false;

    public Solution4079() {
        if (initialized) {
            return;
        }
        initialized = true;
        Arrays.fill(isPrime, true);
        long s = 0;
        for (int i = 2; i < MX; i++) {
            if (isPrime[i]) {
                primes.add(i);
                s += i;
                sum.add(s);
                for (long j = (long) i * i; j < MX; j += i) {
                    isPrime[(int) j] = false;
                }
            }
        }
    }

    public List<Integer> maxPrimes(int n, int s) {
        int i = Collections.binarySearch(primes, n + 1);
        if (i < 0) {
            i = ~i;
        }
        int j = Collections.binarySearch(sum.subList(0, i), (long) s + 1);
        if (j < 0) {
            j = ~j;
        }
        return primes.subList(0, j);
    }

}
