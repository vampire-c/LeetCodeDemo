package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
1202. 交换字符串中的元素
给你一个字符串 s，以及该字符串中的一些「索引对」数组 pairs，其中 pairs[i] = [a, b] 表示字符串中的两个索引（编号从 0 开始）。
你可以 任意多次交换 在 pairs 中任意一对索引处的字符。
返回在经过若干次交换后，s 可以变成的按字典序最小的字符串。
 */
class Solution1202 {
    public static void main(String[] args) {
        String s = "dcab";
        List<List<Integer>> pairs = new ArrayList<>(Arrays.asList(
                new ArrayList<Integer>(Arrays.asList(0, 3)),
                new ArrayList<Integer>(Arrays.asList(1, 2))
        ));
        new Solution1202().smallestStringWithSwaps(s, pairs);
    }

    public String smallestStringWithSwaps(String S, List<List<Integer>> pairs) {
        char[] s = S.toCharArray();
        int n = s.length;

        int[] fa = new int[n];
        Arrays.setAll(fa, i -> i);

        for (List<Integer> p : pairs) {
            int x = find(p.get(0), fa);
            int y = find(p.get(1), fa);
            fa[x] = y;
        }

        List<Integer>[] idxGroup = new ArrayList[n];
        Arrays.setAll(idxGroup, _ -> new ArrayList<>());
        for (int i = 0; i < n; i++) {
            int rt = find(i, fa);
            idxGroup[rt].add(i);
        }

        for (List<Integer> idx : idxGroup) {
            int m = idx.size();
            char[] t = new char[m];
            for (int i = 0; i < m; i++) {
                t[i] = s[idx.get(i)];
            }
            Arrays.sort(t);

            for (int i = 0; i < m; i++) {
                s[idx.get(i)] = t[i];
            }
        }
        return new String(s);
    }

    private int find(int x, int[] fa) {
        if (fa[x] != x) {
            fa[x] = find(fa[x], fa);
        }
        return fa[x];
    }

    public String smallestStringWithSwaps1(String s, List<List<Integer>> pairs) {
        char[] chars = s.toCharArray();
        int n = s.length();
        List<Integer>[] g = new ArrayList[n];
        Arrays.setAll(g, _ -> new ArrayList<>());
        for (List<Integer> p : pairs) {
            int x = p.get(0);
            int y = p.get(1);
            g[x].add(y);
            g[y].add(x);
        }

        boolean[] vis = new boolean[n];
        List<Integer> idx = new ArrayList<>();

        for (int start = 0; start < n; start++) {
            if (vis[start]) {
                continue;
            }

            idx.clear();
            dfs(start, g, vis, idx);
            Collections.sort(idx);

            int m = idx.size();
            char[] t = new char[m];
            for (int i = 0; i < m; i++) {
                t[i] = chars[idx.get(i)];
            }
            Arrays.sort(t);

            for (int i = 0; i < m; i++) {
                chars[idx.get(i)] = t[i];
            }
        }
        return new String(chars);
    }

    private void dfs(int x, List<Integer>[] g, boolean[] vis, List<Integer> idx) {
        vis[x] = true;
        idx.add(x);
        for (int y : g[x]) {
            if (!vis[y]) {
                dfs(y, g, vis, idx);
            }
        }
    }
}
