package leetcode.problems;

/*
3121. 统计特殊字母的数量 II
给你一个字符串 word。如果 word 中同时出现某个字母 c 的小写形式和大写形式，
并且 每个 小写形式的 c 都出现在第一个大写形式的 c 之前，则称字母 c 是一个 特殊字母 。
返回 word 中 特殊字母 的数量。
 */
class Solution3121 {
    public static void main(String[] args) {
        // String word = "aaAbcBC";
        // String word = "AbBCab";
        // String word = "dcbCC";
        // String word = "abDBAbb";
        String word = "cCceDC";
        new Solution3121().numberOfSpecialChars2(word);
    }

    public int numberOfSpecialChars(String word) {
        int lower = 0;
        int upper = 0;
        int invalid = 0;
        for (char c : word.toCharArray()) {
            int bit = 1 << (c & 31);
            if ((c & 32) > 0) {
                lower |= bit;
                if ((upper & bit) > 0) {
                    invalid |= bit;
                }
            } else {
                upper |= bit;
            }
        }
        return Integer.bitCount(lower & upper & ~invalid);
    }

    public int numberOfSpecialChars2(String word) {
        int ans = 0;
        int[] cnt = new int[27];
        for (char c : word.toCharArray()) {
            int x = c & 31;
            if ((c & 32) > 0) {
                if (cnt[x] == 0) {
                    cnt[x] = 1;
                } else if (cnt[x] == 2) {
                    cnt[x] = -1;
                    ans--;
                }
            } else {
                if (cnt[x] == 1) {
                    cnt[x] = 2;
                    ans++;
                } else if (cnt[x] == 0) {
                    cnt[x] = -1;
                }
            }
        }
        return ans;
    }

    public int numberOfSpecialChars1(String word) {
        int ans = 0;
        int[] cnt = new int[26];
        for (char c : word.toCharArray()) {
            if (c >= 'a') {
                if (cnt[c - 'a'] == 0) {
                    cnt[c - 'a'] = 1;
                } else if (cnt[c - 'a'] == 2) {
                    cnt[c - 'a'] = -1;
                    ans--;
                }
            } else {
                if (cnt[c - 'A'] == 1) {
                    cnt[c - 'A'] = 2;
                    ans++;
                } else if (cnt[c - 'A'] == 0) {
                    cnt[c - 'A'] = -1;
                }
            }
        }
        return ans;
    }
}
