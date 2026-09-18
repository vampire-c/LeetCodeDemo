package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/*
给你一个只包含小写字母的字符串 s ，你需要找到 s 中最多数目的非空子字符串，满足如下条件：
这些字符串之间互不重叠，也就是说对于任意两个子字符串 s[i..j] 和 s[x..y] ，要么 j < x 要么 i > y 。
如果一个子字符串包含字符 char ，那么 s 中所有 char 字符都应该在这个子字符串中。
请你找到满足上述条件的最多子字符串数目。如果有多个解法有相同的子字符串数目，请返回这些子字符串总长度最小的一个解。
可以证明最小总长度解是唯一的。
请注意，你可以以 任意 顺序返回最优解的子字符串。
 */
class Solution1520 {
    public static void main(String[] args) {
        String s = "adefaddaccc";
        new Solution1520().maxNumOfSubstrings(s);
    }

    private int l, r;

    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();
        // 记录每种字母的出现位置
        List<Integer>[] pos = new ArrayList[26];
        Arrays.setAll(pos, i -> new ArrayList<>());
        for (int i = 0; i < n; i++) {
            pos[s.charAt(i) - 'a'].add(i);
        }
        // 构建有向图
        List<Integer>[] g = new ArrayList[26];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int i = 0; i < 26; i++) {
            if (pos[i].isEmpty()) {
                continue;
            }
            List<Integer> p = pos[i];
            int l = p.getFirst();
            int r = p.getLast();
            for (int j = 0; j < 26; j++) {
                if (j == i) {
                    continue;
                }
                List<Integer> q = pos[j];
                int k = lowerBound(q, l);
                // [l,r]包含第j个小写字母
                if (k < q.size() && q.get(k) <= r) {
                    g[i].add(j);
                }
            }
        }
        // 遍历有向图
        List<int[]> intervals = new ArrayList<>();
        boolean[] vis = new boolean[26];
        for (int i = 0; i < 26; i++) {
            if (pos[i].isEmpty()) {
                continue;
            }
            // 如果要包含第i个小写字母，最终得到的区间是什么？
            Arrays.fill(vis, false);
            l = n;
            r = 0;
            dfs(i, pos, g, vis);
            intervals.add(new int[]{l, r});
        }
        // 无重叠区间
        // 直接计算所选子串
        List<String> ans = new ArrayList<>();
        intervals.sort(Comparator.comparingInt(a -> a[1]));
        int preR = -1;
        for (int[] p : intervals) {
            int l = p[0];
            int r = p[1];
            if (l > preR) {
                ans.add(s.substring(l, r + 1));
                preR = r;
            }
        }
        return ans;
    }

    private void dfs(int x, List<Integer>[] pos, List<Integer>[] lists, boolean[] vis) {
        vis[x] = true;
        List<Integer> p = pos[x];
        l = Math.min(l, p.getFirst()); // 合并区间
        r = Math.max(r, p.getLast());
        for (int list : lists[x]) {
            if (!vis[list]) {
                dfs(list, pos, lists, vis);
            }
        }
    }

    // 开区间写法
    private int lowerBound(List<Integer> list, int target) {
        // 开区间(left,right)
        int left = -1;
        int right = list.size();
        while (left + 1 < right) { // 区间不为空
            // 循环不变量
            // a[left]<target
            // a[right]>=target
            int mid = (left + right) >>> 1;
            if (list.get(mid) >= target) {
                right = mid;
                // 范围缩小到(left,mid)
            } else {
                left = mid;
                // 范围缩小到(mid,right)
            }
        }
        return right; // right是最小的满足a[right]>=target的下标
    }
}
