package leetcode.problems;

/*
1021. 删除最外层的括号
有效括号字符串为空 ""、"(" + A + ")" 或 A + B ，其中 A 和 B 都是有效的括号字符串，+ 代表字符串的连接。
例如，""，"()"，"(())()" 和 "(()(()))" 都是有效的括号字符串。
如果有效字符串 s 非空，且不存在将其拆分为 s = A + B 的方法，我们称其为原语（primitive），其中 A 和 B 都是非空有效括号字符串。
给出一个非空有效字符串 s，考虑将其进行原语化分解，使得：s = P_1 + P_2 + ... + P_k，其中 P_i 是有效括号字符串原语。
对 s 进行原语化分解，删除分解中每个原语字符串的最外层括号，返回 s 。
 */
class Solution1021 {
    public static void main(String[] args) {
        String s = "(()())(())(()(()))";
        new Solution1021().removeOuterParentheses(s);
    }

    public String removeOuterParentheses(String s) {
        char[] ca = s.toCharArray();
        int size = 0;
        int depth = 0;
        for (char ch : ca) {
            if (ch == '(') {
                if (depth > 0) {
                    ca[size++] = ch;
                }
                depth++;
            } else {
                depth--;
                if (depth > 0) {
                     ca[size++] = ch;
                }
            }
        }
        return new String(ca, 0, size);
    }
}
