package leetcode.problems;

/*
3614. 用特殊操作处理字符串 II
给你一个字符串 s，由小写英文字母和特殊字符：'*'、'#' 和 '%' 组成。
同时给你一个整数 k。
请根据以下规则从左到右处理 s 中每个字符，构造一个新的字符串 result：
 如果字符是 小写 英文字母，则将其添加到 result 中。
 字符 '*' 会 删除 result 中的最后一个字符（如果存在）。
 字符 '#' 会 复制 当前的 result 并追加到其自身后面。
 字符 '%' 会 反转 当前的 result。
返回最终字符串 result 中第 k 个字符（下标从 0 开始）。如果 k 超出 result 的下标索引范围，则返回 '.'。
 */
class Solution3614 {
    public static void main(String[] args) {
        String s = "a#b%c";
        long k = 1;
        new Solution3614().processStr(s, k);
    }

    public char processStr(String s, long k) {
        char[] chars = s.toCharArray();
        long sz = 0;
        for (char c : chars) {
            if (c == '*') {
                sz = Math.max(sz - 1, 0);
            } else if (c == '#') {
                sz *= 2;
            } else if (c != '%') {
                sz++;
            }
        }
        if (k >= sz) {
            return '.';
        }
        for (int i = s.length() - 1; ; i--) {
            char c = chars[i];
            if (c == '*') {
                sz++;
            } else if (c == '#') {
                sz /= 2;
                if (k >= sz) {
                    k -= sz;
                }
            } else if (c == '%') {
                k = sz - 1 - k;
            }else {
                sz--;
                if (k == sz) {
                    return c;
                }
            }
        }
    }

    public char processStr1(String s, long k) {
        char[] chars = s.toCharArray();
        int n = s.length();
        long[] size = new long[n];
        long sz = 0;
        for (int i = 0; i < n; i++) {
            char c = chars[i];
            if (c == '*') {
                sz = Math.max(sz - 1, 0);
            } else if (c == '#') {
                sz *= 2; // 题目保证 sz <= 1e15
            } else if (c != '%') {
                // c 是字母
                sz++;
            }
            size[i] = sz;
        }
        if (k >= size[n - 1]) {
            // 下标越界
            return '.';
        }

        // 迭代
        for (int i = n - 1; ; i--) {
            char c = chars[i];
            sz = size[i];
            if (c == '#') {
                if (k >= sz / 2) {
                    // k 在复制后的右半边
                    k -= sz / 2;
                }
            } else if (c == '%') {
                k = sz - 1 - k;
                // 反转前的下标为 sz-1-k 的字母就是答案
            } else if (c != '*' && k == sz - 1) {
                // 找到答案
                return c;
            }
        }
    }
}
