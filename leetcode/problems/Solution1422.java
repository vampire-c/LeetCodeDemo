package leetcode.problems;

/*
给你一个由若干 0 和 1 组成的字符串 s ，请你计算并返回将该字符串分割成两个 非空 子字符串（即 左 子字符串和 右 子字符串）所能获得的最大得分。
「分割字符串的得分」为 左 子字符串中 0 的数量加上 右 子字符串中 1 的数量。
 */
class Solution1422 {
    public static void main(String[] args) {
        new Solution1422().maxScore("011101");
        // new Solution1422().maxScore("00111");
        // new Solution1422().maxScore("1111");
        // new Solution1422().maxScore("00");
    }

    public int maxScore3(String s) {
        char[] array = s.toCharArray();
        int n = array.length;
        int cnt = 0;
        int delta = 0;
        int maxDelta = -n;
        for (int i = 0; i < n - 1; i++) {
            cnt += array[i] - '0';
            delta += array[i] == '0' ? 1 : -1;
            maxDelta = Math.max(maxDelta, delta);
        }
        return maxDelta + cnt + (array[n - 1] - '0');
    }

    public int maxScore2(String s) {
        char[] array = s.toCharArray();
        int score = 0;
        for (char c : array) {
            score += c - '0';
        }
        int ans = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            score += array[i] == '0' ? 1 : -1;
            ans = Math.max(ans, score);
        }
        return ans;
    }

    public int maxScore1(String s) {
        char[] array = s.toCharArray();
        int right = 0;
        for (char c : array) {
            right += c - '0';
        }
        int ans = 0;
        int left = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (array[i] == '0') {
                left++;
            } else {
                right--;
            }
            ans = Math.max(ans, left + right);
        }
        return ans;
    }

    public int maxScore(String s) {
        int ans = 0;
        int res = 0;
        int l = s.length();
        char[] array = s.toCharArray();
        for (char c : array) {
            if (c == '1') {
                res++;
            }
        }

        for (int i = 0; i < l; i++) {
            if (array[i] == '0') {
                res++;
            } else {
                res--;
            }
            ans = Math.max(ans, res);
        }
        return ans;
    }

}
