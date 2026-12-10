package leetcode.problems;

/*
6. Z 字形变换
将一个给定字符串 s 根据给定的行数 numRows ，以从上往下、从左到右进行 Z 字形排列。
比如输入字符串为 "PAYPALISHIRING" 行数为 3 时，排列如下：
  P   A   H   N
  A P L S I I G
  Y   I   R
之后，你的输出需要从左往右逐行读取，产生出一个新的字符串，比如："PAHNAPLSIIGYIR"。
请你实现这个将字符串进行指定行数变换的函数：
  string convert(string s, int numRows);
 */
class Solution0006 {
    public static void main(String[] args) {
        String s = "PAYPALISHIRING";
        int numRows = 3;
        new Solution0006().convert(s, numRows);
    }

    public String convert(String s, int numRows) {
        int n = s.length();
        char[] chars = s.toCharArray();
        int r = numRows;
        if (r == 1 || r >= n) {
            return s;
        }
        StringBuffer ans = new StringBuffer();
        int t = r * 2 - 2;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j + i < n; j += t) {
                ans.append(chars[j + i]);
                if (0 < i && i < r - 1 && j + t - i < n) {
                    ans.append(chars[j + t - i]);
                }
            }
        }
        return ans.toString();
    }

    public String convert2(String s, int numRows) {
        int n = s.length();
        int r = numRows;
        if (r == 1 || r >= n) {
            return s;
        }
        StringBuffer[] mat = new StringBuffer[r];
        for (int i = 0; i < r; i++) {
            mat[i] = new StringBuffer();
        }
        for (int i = 0, x = 0, t = r * 2 - 2; i < n; i++) {
            mat[x].append(s.charAt(i));
            if (i % t < r - 1) {
                x++;
            } else {
                x--;
            }
        }
        StringBuffer ans = new StringBuffer();
        for (StringBuffer row : mat) {
            ans.append(row);
        }
        return ans.toString();
    }

    public String convert1(String s, int numRows) {
        int n = s.length();
        int r = numRows;
        if (r == 1 || r >= n) {
            return s;
        }
        int t = r * 2 - 2;
        int c = (n + t - 1) / t * (r - 1);
        char[][] mat = new char[r][c];
        for (int i = 0, x = 0, y = 0; i < n; i++) {
            mat[x][y] = s.charAt(i);
            if (i % t < r - 1) {
                // 向下移动
                x++;
            } else {
                // 向右上移动
                x--;
                y++;
            }
        }
        StringBuffer ans = new StringBuffer();
        for (char[] row : mat) {
            for (char ch : row) {
                if (ch != 0) {
                    ans.append(ch);
                }
            }
        }
        return ans.toString();
    }
}
