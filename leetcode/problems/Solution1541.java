package leetcode.problems;

/*
1541. 平衡括号字符串的最少插入次数
给你一个括号字符串 s ，它只包含字符 '(' 和 ')' 。一个括号字符串被称为平衡的当它满足：
任何左括号 '(' 必须对应两个连续的右括号 '))' 。
左括号 '(' 必须在对应的连续两个右括号 '))' 之前。
比方说 "())"， "())(())))" 和 "(())())))" 都是平衡的， ")()"， "()))" 和 "(()))" 都是不平衡的。
你可以在任意位置插入字符 '(' 和 ')' 使字符串平衡。
请你返回让 s 平衡的最少插入次数。
 */
class Solution1541 {
    public static void main(String[] args) {
        String s = "(()))";
        new Solution1541().minInsertions(s);
    }

    public int minInsertions(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;
        int left = 0; // 未配对的左括号个数
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (chars[i] == '(') {
                left++; // 未配对的左括号
                continue;
            }
            if (left > 0) {
                left--; // 左右括号配对
            } else {
                ans++; // 右括号太多了, 补一个左括号
            }
            // 必须有两个连续的右括号, 也就是 chars[i+1] 必须也是右括号
            if (i < n - 1 && chars[i + 1] == ')') {
                i++;
            } else {
                ans++; // 补一个右括号
            }
        }
        // 左括号太多了, 补上缺失的右括号
        return ans + left * 2;
    }
}
