package leetcode.problems;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
301. 删除无效的括号
给你一个由若干括号和字母组成的字符串 s ，删除最小数量的无效括号，使得输入的字符串有效。
返回所有可能的结果。答案可以按 任意顺序 返回。
 */
class Solution0301 {
    public static void main(String[] args) {
        new Solution0301();
    }

    public List<String> removeInvalidParentheses(String s) {
        char[] chars = s.toCharArray();
        int target = 0;
        int left = 0;
        int alpha = 0;
        for (char ch : chars) {
            if (ch == '(') {
                target++;
                left++;
            } else if (ch == ')') {
                left = Math.max(left - 1, 0);
            } else {
                alpha++;
            }
        }
        target -= left; // 移除多余的 left 个左括号
        int totalLength = target * 2 + alpha;
        List<String> ans = new ArrayList<>();
        StringBuilder path = new StringBuilder(totalLength);
        dfs(0, 0, 0, ans, path, chars, target, totalLength);
        return ans;
    }

    // 当前枚举到 chars[i], 已选 left 个左括号和 right 个右括号
    private void dfs(int i, int left, int right, List<String> ans, StringBuilder path, char[] chars, int target, int totalLength) {
        int n = chars.length;
        // 剪枝(最后一个判断条件是剩余字符个数不足以让我们选出 target * 2 个括号)
        if (left < right || left > target || left + right + n - i < target * 2) {
            return;
        }
        if (path.length() == totalLength) {
            ans.add(path.toString());
            return;
        }
        // 在 [i,n-1] 中选一个 chars[j]
        // 注意选 chars[j] 意味着 [i,j-1] 中的字符都没有选
        for (int j = i; j < n; j++) {
            // 考虑选 chars[j]
            // 如果 j<i , 说明 chars[j-1] 没有选
            // 同方法一, 所有等于 chars[j-1] 的字符都不选
            char ch = chars[j];
            if (j > i && ch == chars[j - 1]) {
                continue;
            }
            path.append(ch);
            int l = left + (ch == '(' ? 1 : 0);
            int r = right + (ch == ')' ? 1 : 0);
            dfs(j + 1, l, r, ans, path, chars, target, totalLength);
            path.deleteCharAt(path.length() - 1); // 恢复现场
            if (ch != '(' && ch != ')') {
                break; // 字母必须选
            }
        }
    }

    public List<String> removeInvalidParentheses2(String s) {
        char[] chars = s.toCharArray();
        int target = 0;
        int left = 0;
        for (char ch : chars) {
            if (ch == '(') {
                target++;
                left++;
            } else if (ch == ')' && left > 0) {
                left--;
            }
        }
        target -= left; // 移除多余的 left 个左括号
        List<String> ans = new ArrayList<>();
        StringBuilder path = new StringBuilder();
        dfs2(0, 0, 0, ans, path, chars, target);
        return ans;
    }

    // 当前枚举到 chars[i], 已选 left 个左括号和 right 个右括号
    private void dfs2(int i, int left, int right, List<String> ans, StringBuilder path, char[] chars, int target) {
        int n = chars.length;
        // 剪枝(最后一个判断条件是剩余字符个数不足以让我们选出 target * 2 个括号)
        if (left < right || left > target || left + right + n - i < target * 2) {
            return;
        }
        if (i == n) { // 上面剪枝了, 这里一定选了 target 个左右括号
            ans.add(path.toString());
            return;
        }
        char ch = chars[i];

        // 不选 ch
        if (ch == '(' || ch == ')') {
            // 后面所有等于 ch 的括号都不选
            // 如果不跳过这些括号, 会导致 [选 ch 不选 ch‘] 和 [不选 ch 选 ch’] 这两种情况都会加到 ans 中, 这就重复了
            int j = i + 1;
            while (j < n && chars[j] == ch) {
                j++;
            }
            dfs2(j, left, right, ans, path, chars, target);
        }

        // 选 ch
        if (ch == '(') {
            left++;
        } else if (ch == ')') {
            right++;
        }
        path.append(ch);
        dfs2(i + 1, left, right, ans, path, chars, target);
        path.deleteCharAt(path.length() - 1); // 恢复现场
    }

    public List<String> removeInvalidParentheses1(String s) {
        ArrayList<String> ans = new ArrayList<>();
        Set<String> cur = new HashSet<>();
        cur.add(s); // 起点
        while (true) {
            for (String t : cur) {
                if (isValid1(t)) {
                    ans.add(t);
                }
            }
            if (!ans.isEmpty()) { // cur 中存在有效括号字符串
                return ans;
            }
            Set<String> nxt = new HashSet<>();
            for (String t : cur) {
                // 枚举删除 t[i]
                for (int i = 0; i < t.length(); i++) {
                    char ch = t.charAt(i);
                    if (ch == '(' || ch == ')') {
                        nxt.add(t.substring(0, i) + t.substring(i + 1));
                    }
                }
            }
            cur = nxt;
        }


    }

    private boolean isValid1(String s) {
        int left = 0; // 未配对的左括号的个数
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                left++;
            } else if (ch == ')') {
                if (left == 0) { // 右括号太多了
                    return false;
                }
                left--; // 左右括号配对
            }
        }
        return left == 0; // 所有左括号都要有对应的右括号
    }

}
