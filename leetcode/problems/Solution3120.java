package leetcode.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*
给你一个字符串 word。如果 word 中同时存在某个字母的小写形式和大写形式，则称这个字母为 特殊字母 。
返回 word 中 特殊字母 的数量。
 */
class Solution3120 {
    public static void main(String[] args) {
        String word = "aaAbcBC";
        new Solution3120().numberOfSpecialChars(word);
    }

    public int numberOfSpecialChars3(String word) {
        int ans = 0;
        char[] ca = word.toCharArray();
        int[] cnt = new int[27];
        Arrays.sort(ca);
        for (char c : ca) {
            int x = c & 31;
            if ((c & 32) > 0) {
                if (cnt[x] == 1) {
                    ans++;
                    cnt[x] = 0;
                }
            } else {
                cnt[x] = 1;
            }
        }
        return ans;
    }

    public int numberOfSpecialChars(String word) {
        Set<Character> set = new HashSet<>();
        for (char c : word.toCharArray()) {
            set.add(c);
        }
        int ans = 0;
        for (char c = 'a'; c <= 'z'; c++) {
            if (set.contains(c) && set.contains((char) (c - 'a' + 'A'))) {
                ans++;
            }
        }
        return ans;
    }

    public int numberOfSpecialChars1(String word) {
        int[] mask = new int[2];
        // 大写字母集合，小写字母集合
        for (char c : word.toCharArray()) {
            // 用c>>5&1区分大小写，c&31获取c是第几个字母
            mask[c >> 5 & 1] |= 1 << (c & 21);
        }
        return Integer.bitCount(mask[0] & mask[1]);
        // 计算交集大小
    }
}
