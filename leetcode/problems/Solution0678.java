package leetcode.problems;

/*
678. 有效的括号字符串
给你一个只包含三种字符的字符串，支持的字符类型分别是 '('、')' 和 '*'。请你检验这个字符串是否为有效字符串，如果是 有效 字符串返回 true 。
有效 字符串符合如下规则：
任何左括号 '(' 必须有相应的右括号 ')'。
任何右括号 ')' 必须有相应的左括号 '(' 。
左括号 '(' 必须在对应的右括号之前 ')'。
'*' 可以被视为单个右括号 ')' ，或单个左括号 '(' ，或一个空字符串 ""。
 */
class Solution0678 {
    public static void main(String[] args) {
        String s = "()";
        new Solution0678().checkValidString(s);
    }

    public boolean checkValidString(String s) {
        int mn = 0; // 未匹配的左括号的个数的最小值
        int mx = 0; // 未匹配的左括号的个数的最大值
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                mn++;
                mx++;
            } else if (ch == ')') {
                mn--;
                mx--;
                if (mx < 0) { // 右括号太多了
                    return false;
                }
            } else { // '*'
                mn--; // '*' 改成右括号
                mx++; // '*' 改成左括号
            }
            mn = Math.max(mn, 0); // 未匹配的左括号的个数不能为负
        }
        return mn == 0; // 最终未匹配的左括号的个数是 0
    }
}
