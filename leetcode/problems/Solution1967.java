package leetcode.problems;

import java.util.ArrayDeque;
import java.util.Queue;

/*
给你一个字符串数组 patterns 和一个字符串 word ，统计 patterns 中有多少个字符串是 word 的子字符串。返回字符串数目。
子字符串 是字符串中的一个连续字符序列。
 */
class Solution1967 {
    public static void main(String[] args) {
        new Solution1967().numOfStrings(new String[]{"a", "abc", "bc"}, "abc");
    }

    public int numOfStrings(String[] patterns, String word) {
        AhoCorasick ac = new AhoCorasick();
        for (String pattern : patterns) {
            ac.put(pattern);
        }
        ac.buildFail();
        Node cur = ac.root;
        int ans = 0;
        for (char ch : word.toCharArray()) {
            cur = cur.son[ch - 'a'];
            for (Node match = cur; match.cnt >= 0; match = match.last) {
                ans += match.cnt;
                match.cnt = -1;
            }
        }
        return ans;
    }

    public int numOfStrings1(String[] patterns, String word) {
        int ans = 0;
        for (String pattern : patterns) {
            if (word.contains(pattern)) {
                ans++;
            }
        }
        return ans;
    }
}


class Node {
    Node[] son = new Node[26];
    Node fail;
    Node last;
    int cnt;
}

class AhoCorasick {
    Node root = new Node();

    void put(String pattern) {
        Node cur = root;
        for (char ch : pattern.toCharArray()) {
            ch -= 'a';
            if (cur.son[ch] == null) {
                cur.son[ch] = new Node();
            }
            cur = cur.son[ch];
        }
        cur.cnt++;
    }

    void buildFail() {
        root.fail = root.last = root;
        Queue<Node> q = new ArrayDeque<>();
        for (int i = 0; i < root.son.length; i++) {
            Node son = root.son[i];
            if (son == null) {
                root.son[i] = root;
                continue;
            }
            son.fail = son.last = root;
            q.add(son);
        }
        while (!q.isEmpty()) {
            Node cur = q.poll();
            for (int i = 0; i < 26; i++) {
                Node son = cur.son[i];
                if (son == null) {
                    cur.son[i] = cur.fail.son[i];
                    continue;
                }
                son.fail = cur.fail.son[i];
                son.last = son.fail.cnt > 0 ? son.fail : son.fail.last;
                q.add(son);
            }
        }
    }

}
