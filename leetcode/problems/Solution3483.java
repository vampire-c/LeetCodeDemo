package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
给你一个数字数组 digits，你需要从中选择三个数字组成一个三位偶数，你的任务是求出 不同 三位偶数的数量。
注意：每个数字在三位偶数中都只能使用 一次 ，并且 不能 有前导零。
 */
class Solution3483 {
    public static void main(String[] args) {
        int[] digits = {1, 2, 3, 4};
        new Solution3483().totalNumbers(digits);
    }


    public int totalNumbers(int[] digits) {
        int[] cnt = new int[10];
        for (int digit : digits) {
            cnt[digit]++;
        }
        int nonZeros = 0;
        int kinds = 0;
        int singles = 0;
        for (int d = 0; d < 10; d++) {
            if (cnt[d] == 0) {
                continue;
            }
            kinds++;
            if (d > 0) {
                nonZeros++;
                if (cnt[d] == 1) {
                    singles++;
                }
            }
        }
        int ans = 0;
        // 枚举个位填偶数 d
        for (int d = 0; d < 10; d += 2) {
            int c = cnt[d];
            if (c == 0) {
                continue;
            }
            // 十位填任意数字
            int k = kinds;
            if (c == 1) {
                k--;
            }
            // 百位填任意非零数字
            int nz = nonZeros;
            if (d > 0 && c == 1) {
                nz--;
            }
            // 恰好出现一次的非零数字，不能同时填入十位和百位
            int s = singles;
            if (d > 0) {
                if (c == 1) {
                    s--;
                } else if (c == 2) {
                    s++; // 个位数填入d后，d恰好出现一次
                }
            }
            ans += k * nz - s;
        }
        return ans;
    }

    public int totalNumbers1(int[] digits) {
        Set<Integer> set = new HashSet<>();
        int l = digits.length;
        for (int i = 0; i < l; i++) {
            int ge = digits[i]; // 个位数
            if (ge % 2 != 0) {
                continue;
            }
            for (int j = 0; j < l; j++) {
                int shi = digits[j]; // 十位数
                if (j == i) {
                    continue;
                }
                for (int k = 0; k < l; k++) {
                    int bai = digits[k]; // 百位数
                    if (bai == 0 || k == i || k == j) {
                        continue;
                    }
                    set.add(bai * 100 + shi * 10 + ge);
                }
            }
        }
        return set.size();
    }
}
