package leetcode.problems;

/*
2060. 同源字符串检测
原字符串由小写字母组成，可以按下述步骤编码：
  任意将其 分割 为由若干 非空 子字符串组成的一个 序列 。
  任意选择序列中的一些元素（也可能不选择），然后将这些元素替换为元素各自的长度（作为一个数字型的字符串）。
  重新 顺次连接 序列，得到编码后的字符串。
例如，编码 "abcdefghijklmnop" 的一种方法可以描述为：
  将原字符串分割得到一个序列：["ab", "cdefghijklmn", "o", "p"] 。
  选出其中第二个和第三个元素并分别替换为它们自身的长度。序列变为 ["ab", "12", "1", "p"] 。
  重新顺次连接序列中的元素，得到编码后的字符串："ab121p" 。
给你两个编码后的字符串 s1 和 s2 ，由小写英文字母和数字 1-9 组成。如果存在能够同时编码得到 s1 和 s2 原字符串，返回 true ；否则，返回 false。
注意：生成的测试用例满足 s1 和 s2 中连续数字数不超过 3 。
 */
class Solution2060 {
    public static void main(String[] args) {
        String s1 = "internationalization";
        String s2 = "i18n";
        new Solution2060().possiblyEquals(s1, s2);
    }

    private static final int BIAS = 999;

    public boolean possiblyEquals(String s1, String s2) {
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        boolean[][][] vis = new boolean[a.length + 1][b.length + 1][BIAS * 2 + 1];
        return dfs(0, 0, 0, a, b, vis);
    }

    private boolean dfs(int i, int j, int d, char[] s1, char[] s2, boolean[][][] vis) {
        if (i == s1.length && j == s2.length) {
            return d == 0;
        }
        if (vis[i][j][d + BIAS]) {
            // 之前访问 (i,j,d) 的时候没有返回 true，那么重复递归也不会返回 true
            return false;
        }
        vis[i][j][d + BIAS] = true;

        // 展开 s1 的数字
        if (i < s1.length && Character.isDigit(s1[i])) {
            int x = 0;
            for (int k = i; k < s1.length && Character.isDigit(s1[k]); k++) {
                x = x * 10 + s1[k] - '0';
                if (dfs(k + 1, j, d + x, s1, s2, vis)) {
                    return true;
                }
            }
            return false;
        }

        // 展开 s2 的数字
        if (j < s2.length && Character.isDigit(s2[j])) {
            int x = 0;
            for (int k = j; k < s2.length && Character.isDigit(s2[k]); k++) {
                x = x * 10 + s2[k] - '0';
                if (dfs(i, k + 1, d - x, s1, s2, vis)) {
                    return true;
                }
            }
            return false;
        }

        // 现在 s1[i] 和 s2[j] 都是字母
        if (d < 0) { // s2 的一个问号与字母 s1[i] 匹配
            return i < s1.length && dfs(i + 1, j, d + 1, s1, s2, vis);
        }
        if (d > 0) { // s1 的一个问号与字母 s2[j] 匹配
            return j < s2.length && dfs(i, j + 1, d - 1, s1, s2, vis);
        }
        // 如果一个是字母另一个下标越界，或者两个字母不相等，那么匹配失败，否则继续匹配
        return i < s1.length && j < s2.length && s1[i] == s2[j] && dfs(i + 1, j + 1, 0, s1, s2, vis);
    }

}
