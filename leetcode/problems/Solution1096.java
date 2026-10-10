package leetcode.problems;

import java.util.*;

/*
1096. 花括号展开 II
如果你熟悉 Shell 编程，那么一定了解过花括号展开，它可以用来生成任意字符串。
花括号展开的表达式可以看作一个由 花括号、逗号 和 小写英文字母 组成的字符串，定义下面几条语法规则：
如果只给出单一的元素 x，那么表达式表示的字符串就只有 "x"。R(x) = {x}
例如，表达式 "a" 表示字符串 "a"。
而表达式 "w" 就表示字符串 "w"。
当两个或多个表达式并列，以逗号分隔，我们取这些表达式中元素的并集。R({e_1,e_2,...}) = R(e_1) ∪ R(e_2) ∪ ...
例如，表达式 "{a,b,c}" 表示字符串 "a","b","c"。
而表达式 "{{a,b},{b,c}}" 也可以表示字符串 "a","b","c"。
要是两个或多个表达式相接，中间没有隔开时，我们从这些表达式中各取一个元素依次连接形成字符串。R(e_1 + e_2) = {a + b for (a, b) in R(e_1) × R(e_2)}
例如，表达式 "{a,b}{c,d}" 表示字符串 "ac","ad","bc","bd"。
表达式之间允许嵌套，单一元素与表达式的连接也是允许的。
例如，表达式 "a{b,c,d}" 表示字符串 "ab","ac","ad"。
例如，表达式 "a{b,c}{d,e}f{g,h}" 可以表示字符串 "abdfg", "abdfh", "abefg", "abefh", "acdfg", "acdfh", "acefg", "acefh"。
给出表示基于给定语法规则的表达式 expression，返回它所表示的所有字符串组成的有序列表。
假如你希望以「集合」的概念了解此题，也可以通过点击 “显示英文描述” 获取详情。
 */
class Solution1096 {
    public static void main(String[] args) {
        String expression = "{a,b}{c,{d,e}}";
        new Solution1096().braceExpansionII(expression);
    }

    public List<String> braceExpansionII(String expression) {
        List<Set<String>[]> stack = new ArrayList<>();
        Set<String> res = new HashSet<>();
        Set<String> cur = new HashSet<>();
        cur.add(""); // 加个空串, 简化后续判断逻辑

        for (char ch : expression.toCharArray()) {
            if (Character.isLowerCase(ch)) { // 字母
                Set<String> newSet = new HashSet<>();
                for (String s : cur) {
                    newSet.add(s + ch);
                    // 把 ch 添加到 cur 每个字符串的末尾
                }
                cur = newSet;
            } else if (ch == ',') { // 取并集
                res.addAll(cur); // 把 cur 中的字符串都添加到 res 中
                cur.clear();
                cur.add("");
            } else if (ch == '{') { // 递
                // 模拟递归
                stack.add(new Set[]{res, cur}); // 递归前, 把局部变量 res 和 cur 保存到栈中
                res = new HashSet<>(); // 递归, 初始化 res 和 cur
                cur = new HashSet<>();
                cur.add("");
            } else { // 归
                res.addAll(cur);
                Set<String> subRes = res; // 递归结束, 返回值为 subRes

                // 从栈中恢复递归之前保存的局部变量
                Set<String>[] p = stack.removeLast();
                res = p[0];
                cur = p[1];

                // 计算 cur 和 subRes 的笛卡尔积
                Set<String> newSet = new HashSet<>();
                for (String s : cur) {
                    for (String t : subRes) {
                        newSet.add(s + t);
                    }
                }
                cur = newSet;
            }
        }
        res.addAll(cur);
        List<String> ans = new ArrayList<>(res);
        Collections.sort(ans);
        return ans;
    }

    private int i = 0;

    public List<String> braceExpansionII1(String expression) {
        char[] chars = expression.toCharArray();
        List<String> ans = new ArrayList<>(dfs(chars));
        Collections.sort(ans);
        return ans;
    }

    private Set<String> dfs(char[] expression) {
        Set<String> res = new HashSet<>();
        Set<String> cur = new HashSet<>();
        cur.add(""); // 加个空串，简化后续判断逻辑
        while (i < expression.length) {
            char ch = expression[i];
            i++;

            if (ch == '}') { // 归
                break;
            }
            if (ch == ',') { // 取并集
                res.addAll(cur); // 把 cur 中的字符串都添加到 res 中
                cur.clear();
                cur.add("");
            } else if (ch == '{') { // 递
                Set<String> subRes = dfs(expression);
                // 计算 cur 和 subRes 的笛卡尔积
                Set<String> newSet = new HashSet<>();
                for (String s : cur) {
                    for (String t : subRes) {
                        newSet.add(s + t);
                    }
                }
                cur = newSet;
            } else { // ch 是字母
                Set<String> newSet = new HashSet<>();
                for (String s : cur) {
                    newSet.add(s + ch); // 把 ch 添加到 cur 每个字符串的末尾
                }
                cur = newSet;
            }
        }
        res.addAll(cur);
        return res;
    }


}
