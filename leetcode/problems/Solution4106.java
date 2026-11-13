package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
4106. 找出两个字符串的不匹配片段
给你两个长度相同的字符串 s1 和 s2。
不匹配片段 是一个 极大连续 下标区间，其中每个下标处 s1 和 s2 的字符都不相同。
返回一个二维数组，其中包含每个不匹配片段对应的 [sub1, sub2]，sub1 和 sub2 分别是 s1 和 s2 中对应的 子字符串。
请按片段起始下标的 递增 顺序返回。如果没有不匹配片段，则返回一个空数组。
 */
class Solution4106 {
    public static void main(String[] args) {
        String s1 = "earth";
        String s2 = "empty";
        new Solution4106().findMismatchedSegments(s1, s2);
    }

    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        char[] ca1 = s1.toCharArray();
        char[] ca2 = s2.toCharArray();
        int n = ca1.length;
        int start = 0;
        List<List<String>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (ca1[i] == ca2[i]) {
                start = i + 1; // 记录段的起点
            } else if (i == n - 1 || ca1[i + 1] == ca2[i + 1]) { // i+1 相同,所以 i 是这一段的末尾
                ans.add(List.of(
                        s1.substring(start, i + 1),
                        s2.substring(start, i + 1)
                ));
            }
        }
        return ans;
    }

    public List<List<String>> findMismatchedSegments1(String s1, String s2) {
        List<List<String>> ans = new ArrayList<>();
        int l = s1.length();
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < l; i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            if (c1 != c2) {
                sb1.append(c1);
                sb2.append(c2);
            } else if (!sb1.isEmpty()) {
                ans.add(List.of(sb1.toString(), sb2.toString()));
                sb1.setLength(0);
                sb2.setLength(0);
            }
        }
        if (!sb1.isEmpty()) {
            ans.add(List.of(sb1.toString(), sb2.toString()));
        }
        return ans;
    }
}
