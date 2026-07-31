package leetcode.problems;

import java.util.*;

/*
给你一个字符串 word，由小写英文字母组成。
电话键盘上的按键与 不同 小写英文字母集合相映射，可以通过按压按键来组成单词。例如，按键 2 对应 ["a","b","c"]，我们需要按一次键来输入 "a"，按两次键来输入 "b"，按三次键来输入 "c"。
现在允许你将编号为 2 到 9 的按键重新映射到 不同 字母集合。每个按键可以映射到 任意数量 的字母，但每个字母 必须 恰好 映射到 一个 按键上。你需要找到输入字符串 word 所需的 最少 按键次数。
返回重新映射按键后输入 word 所需的 最少 按键次数。
下面给出了一种电话键盘上字母到按键的映射作为示例。注意 1，*，# 和 0 不 对应任何字母。
 */
class Solution3016 {
    public static void main(String[] args) {
        String word = "qwerasdfzxcvqwerasdfzxcvqwerasdfzxcvqwerasdfzxcvqwerasdfzxcvqwerasdfzxcvqqqqwwweer";
        new Solution3016().minimumPushes(word);
    }

     public int minimumPushes(String word) {
        int[] ints = new int[26];
        char[] ca = word.toCharArray();
        for (char c : ca) {
            ints[c - 'a']++;
        }
        Arrays.sort(ints);
        int ans = 0;
        int idx = 1;
        int cnt = 1;
        for (int i = 25; i >= 0; i--) {
            if (ints[i] == 0) break;
            ans += cnt * ints[i];
            if (idx % 8 == 0) {
                cnt++;
            }
            idx++;
        }
        return ans;
    }

    public int minimumPushes1(String word) {
        int l = word.length();
        char[] ca = word.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        for (char c : ca) {
            map.merge(c, 1, Integer::sum);
        }
        int idx = 1;
        int cnt = 1;
        int ans = 0;
        List<Map.Entry<Character, Integer>> list = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .toList();
        for (Map.Entry<Character, Integer> entry : list) {
            ans += cnt * entry.getValue();
            if (idx % 8 == 0) {
                cnt++;
            }
            idx++;
        }
        return ans;
    }
}
