package leetcode.problems;

import java.util.ArrayDeque;
import java.util.Deque;

/*
856. 括号的分数
给定一个平衡括号字符串 S，按下述规则计算该字符串的分数：
() 得 1 分。
AB 得 A + B 分，其中 A 和 B 是平衡括号字符串。
(A) 得 2 * A 分，其中 A 是平衡括号字符串。
 */
class Solution0856 {
    public static void main(String[] args) {
        String s = "(()(()))";
        new Solution0856().scoreOfParentheses(s);
    }

    public int scoreOfParentheses(String s) {
        int bal = 0;
        int n = s.length();
        int res = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                bal++;
            } else {
                bal--;
            }
            if (s.charAt(i) == ')' && s.charAt(i - 1) == '(') {
                res += 1 << bal;
            }
        }
        return res;
    }

    public int scoreOfParentheses2(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(0);
            } else {
                int v = stack.pop();
                Integer pop = stack.pop();
                int max = Math.max(2 * v, 1);
                int top = pop + max;
                stack.push(top);
            }
        }
        return stack.pop();
    }

    public int scoreOfParentheses1(String s) {
        if (s.length() == 2) {
            return 1;
        }
        int bal = 0;
        int n = s.length();
        int len = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                bal++;
            } else {
                bal--;
            }
            if (bal == 0) {
                len = i + 1;
                break;
            }
        }
        if (len == n) {
            String substring = s.substring(1, n - 1);
            return 2 * scoreOfParentheses1(substring);
        } else {
            String substring1 = s.substring(0, len);
            int i1 = scoreOfParentheses1(substring1);
            String substring2 = s.substring(len);
            int i2 = scoreOfParentheses1(substring2);
            return i1 + i2;
        }
    }
}
