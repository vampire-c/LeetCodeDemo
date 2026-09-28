package leetcode.problems;

/*
1614. 括号的最大嵌套深度
给定 有效括号字符串 s，返回 s 的 嵌套深度。嵌套深度是嵌套括号的 最大 数量。
 */
class Solution1614 {
    public static void main(String[] args) {
        new Solution1614().maxDepth("(1+(2*3)+((8)/4))+1");
        new Solution1614().maxDepth("(1)+((2))+(((3)))");
        new Solution1614().maxDepth("()(())((()()))");
    }

    public int maxDepth(String s) {
        char[] ca = s.toCharArray();
        int ans = 0;
        int cnt = 0;
        for (char c : ca) {
            if (c == '(') {
                cnt++;
                ans = Math.max(ans, cnt);
            } else if (c == ')') {
                cnt--;
            }

        }
        return ans;
    }

}
