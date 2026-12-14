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

        char[] sChars = s.toCharArray();
        int n = sChars.length;
        int j0 = 0; // 在不修改的情况下，s 的前缀 [0, j0-1] 是 t 的当前前缀的子序列
        int j1 = 0; // 在改过一次的情况下，s 的前缀 [0, j1-1] 是 t 的当前前缀的子序列
        for (char ch : t.toCharArray()) {
            // j1 普通匹配
            if (sChars[j1] == ch) {
                j1++;
            }

            // 也可以修改 sChars[j0] 为 ch，强行匹配
            j1 = Math.max(j1, j0 + 1);

            // j0 普通匹配
            if (sChars[j0] == ch) {
                j0++;
            }

            if (j1 == n) {
                // s 是 t 的子序列
                return true;
            }
        }
        return false;
    }

    public boolean canMakeSubsequence2(String s, String t) {
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();
        int sl = s.length();
        int tl = t.length();
        // sChars[i,sl-1] 是 tChars[suf[i]tl-1] 的子序列（如果 suf[i]=-1 则不是子序列）
        int[] suf = new int[sl + 1];
        suf[sl] = tl;
        int j = tl;
        for (int i = sl - 1; i >= 0; i--) {
            // 上一轮循环 sChars[i+1] 匹配了 tChars[j]，减一后继续匹配 sChars[i]
            j--;
            while (j >= 0 && tChars[j] != sChars[i]) {
                j--;
            }
            suf[i] = j;
        }
        if (suf[0] >= 0) {
            // s 已是 t 的子序列
            return true;
        }
        int pre = -1;
        for (int i = 0; i < sl; i++) {
            // 此时 sChars[0,i-1] 是 tChars[0,pre] 的子序列（如果 pre=tl 则不是子序列）
            // 修改 sChars[i]，那么在 pre 和 suf[i+1] 之间，至少要有一个字母
            if (suf[i + 1] - pre > 1) {
                return true;
            }
            // 上一轮循环 sChars[i-1] 匹配了 tChars[pre]，加一后继续匹配 sChars[i]
            pre++;
            while (pre < tl && tChars[pre] != sChars[i]) {
                pre++;
            }
        }
        return false;
    }

    public boolean canMakeSubsequence1(String s, String t) {
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();
        int sl = s.length();
        int tl = t.length();
        // sChars[suf[i]:] 是 tChars[i:] 的子序列
        int[] suf = new int[tl + 1];
        suf[tl] = sl;
        int j = sl;
        for (int i = tl - 1; i >= 0; i--) {
            if (sChars[j - 1] == tChars[i]) {
                j--;
                if (j == 0) {
                    // s 已是 t 的子序列
                    return true;
                }
            }
            suf[i] = j;
        }
        int pre = -1;
        for (int i = 0; i < tl; i++) {
            // 此时 sChars[:pre+1] 是 tChars[:i] 的子序列
            if (pre + 2 == suf[i + 1]) {
                return true;
            }
            if (sChars[pre + 1] == tChars[i]) {
                pre++;
            }
        }
        return false;
    }
}
