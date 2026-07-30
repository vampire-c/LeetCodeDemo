package leetcode.problems;

/*
给你一个字符串 word，由 不同 小写英文字母组成。
电话键盘上的按键与 不同 小写英文字母集合相映射，可以通过按压按键来组成单词。例如，按键 2 对应 ["a","b","c"]，我们需要按一次键来输入 "a"，按两次键来输入 "b"，按三次键来输入 "c"。
现在允许你将编号为 2 到 9 的按键重新映射到 不同 字母集合。每个按键可以映射到 任意数量 的字母，但每个字母 必须 恰好 映射到 一个 按键上。你需要找到输入字符串 word 所需的 最少 按键次数。
返回重新映射按键后输入 word 所需的 最少 按键次数。
下面给出了一种电话键盘上字母到按键的映射作为示例。注意 1，*，# 和 0 不 对应任何字母。
 */
class Solution3014 {
    public static void main(String[] args) {
        // new Solution3014().minimumPushes("abcde");
        new Solution3014().minimumPushes("xycdefghij");
    }

    public int minimumPushes(String word) {
        int n = word.length();
        int k = n / 8;
        int ans = 0;
        ans = (int) (8 * 0.5 * k * (k + 1) + (n % 8) * (k + 1));
        ans = 4 * k * (k + 1) + (n % 8) * (k + 1);
        ans = (4 * k + n % 8) * (k + 1);
        return ans;
    }

    public int minimumPushes1(String word) {
        int l = word.length();
        int x = l / 8;
        int ans = 0;
        int i = 1;
        while (i <= x) {
            ans += i * 8;
            i++;
        }
        ans += (l % 8) * i;
        return ans;
    }
}
