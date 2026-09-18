package leetcode.problems;

/*
3983. 一次替换后的子序列
给你两个由小写英文字母组成的字符串 s 和 t。
你最多可以选择 s 中的一个下标，并将该下标处的字符 替换 为任意小写英文字母。
如果可以使 s 成为 t 的一个 子序列，则返回 true；否则返回 false。
子序列 是指通过删除另一个字符串中的某些字符或不删除任何字符，并且不改变剩余字符相对顺序后得到的字符串。
 */
class Solution3983 {
    public static void main(String[] args) {
        String s = "cat";
        String t = "chat";
        new Solution3983().canMakeSubsequence(s, t);
    }

    public boolean canMakeSubsequence(String s, String t) {
        if (s.length() > t.length()) {
            return false;
        }
        char[] sca = s.toCharArray();
        int sl = s.length();
        int j0 = 0;
        int j1 = 0;
        for (char ch : t.toCharArray()) {
            if (sca[j1] == ch) {
                j1++;
            }
            j1 = Math.max(j1, j0 + 1);
            if (sca[j0] == ch) {
                j0++;
            }
            if (j1 == sl) {
                return true;}
        }

        return false;
    }

    public boolean canMakeSubsequence2(String s, String t) {
        char[] sca = s.toCharArray();
        char[] tca = t.toCharArray();
        int sl = s.length();
        int tl = t.length();
        int[] suf = new int[sl + 1];
        suf[sl] = tl;
        int j = tl;
        for (int i = sl - 1; i >= 0; i--) {
            j--;
            while (j >= 0 && tca[j] != sca[i]) {
                j--;
            }
            suf[i] = j;
        }
        if (suf[0] >= 0) {
            return true;
        }
        int pre = -1;
        for (int i = 0; i < sl; i++) {
            if (suf[i + 1] - pre > 1) {
                return true;
            }
            pre++;
            while (pre < tl && tca[pre] != sca[i]) {
                pre++;
            }
        }
        return false;
    }

    public boolean canMakeSubsequence1(String s, String t) {
        char[] sca = s.toCharArray();
        char[] tca = t.toCharArray();
        int sl = s.length();
        int tl = t.length();
        int[] suf = new int[tl + 1];
        suf[tl] = sl;
        int j = sl;
        for (int i = tl - 1; i >= 0; i--) {
            if (sca[j - 1] == tca[i]) {
                j--;
                if (j == 0) {
                    return true;
                }
            }
            suf[i] = j;
        }
        int pre = -1;
        for (int i = 0; i < tl; i++) {
            if (pre + 2 == suf[i + 1]) {
                return true;
            }
            if (sca[pre + 1] == tca[i]) {
                pre++;
            }
        }
        return false;
    }
}
