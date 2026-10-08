package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
22. 括号生成
数字 n 代表生成括号的对数，请你设计一个函数，用于能够生成所有可能的并且 有效的 括号组合。
 */
class Solution0022 {
    public static void main(String[] args) {
        int n = 3;
        new Solution0022().generateParenthesis(n);
    }

    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        dfs(0, 0, n, path, ans);
        return ans;
    }

    // 目前填了 i 个括号
    // 这 i 个括号中的左括号个数 - 右括号个数 = balance
    private void dfs(int i, int balance, int n, List<Integer> path, List<String> ans) {
        if (path.size() == n) {
            char[] s = new char[n * 2];
            Arrays.fill(s, ')');
            for (int j : path) {
                s[j] = '(';
            }
            ans.add(new String(s));
            return;
        }
        // 枚举填 right = 0,1,2,....,balance 个右括号
        for (int right = 0; right <= balance; right++) {
            // 先填 right 个右括号, 然后填 1 个左括号, 记录左括号的下标 i + right
            path.add(i + right);
            dfs(i + right + 1, balance - right + 1, n, path, ans);
            path.removeLast(); // path.remove(path.size()-1);
        }
    }

    public List<String> generateParenthesis1(int n) {
        List<String> ans = new ArrayList<>();
        char[] path = new char[n * 2]; // 所有括号长度都一样 2n
        dfs1(0, 0, n, path, ans); // 一开始没有填括号
        return ans;
    }

    // 目前填了 left 个左括号, right 个右括号
    private void dfs1(int left, int right, int n, char[] path, List<String> ans) {
        if (right == n) { // 填完 2n 个括号
            ans.add(new String(path));
            return;
        }
        if (left < n) { // 可以填左括号
            path[left + right] = '('; // 直接覆盖
            dfs1(left + 1, right, n, path, ans);
        }
        if (right < left) { // 可以填右括号
            path[left + right] = ')'; // 直接覆盖
            dfs1(left, right + 1, n, path, ans);
        }
    }


}
