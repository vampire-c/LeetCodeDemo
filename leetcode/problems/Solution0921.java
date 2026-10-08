package leetcode.problems;

/*
921. 使括号有效的最少添加
只有满足下面几点之一，括号字符串才是有效的：
它是一个空字符串，或者
它可以被写成 AB （A 与 B 连接）, 其中 A 和 B 都是有效字符串，或者
它可以被写作 (A)，其中 A 是有效字符串。
给定一个括号字符串 s ，在每一次操作中，你都可以在字符串的任何位置插入一个括号
例如，如果 s = "()))" ，你可以插入一个开始括号为 "(()))" 或结束括号为 "())))" 。
返回 为使结果字符串 s 有效而必须添加的最少括号数。
 */
class Solution0921 {
    public static void main(String[] args) {
        String s = "())";
        new Solution0921().minAddToMakeValid(s);
    }

    public int minAddToMakeValid(String s) {
        int left = 0; // 未配对的左括号的个数
        int ans = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                left++;
            } else if (left > 0) {
                left--; // 左右括号配对
            } else { // 右括号太多了
                ans++; // 在 ch 左边任意位置插入一个左括号, 与 ch 配对
            }
        }
        // 循环结束后, 如果 left > 0, 说明有 left 个多余的左括号
        // 在 s 末尾插入 left 个右括号
        return ans + left;
    }
}
