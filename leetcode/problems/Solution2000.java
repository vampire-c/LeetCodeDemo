package leetcode.problems;

/*
给你一个下标从 0 开始的字符串 word 和一个字符 ch 。找出 ch 第一次出现的下标 i ，反转 word 中从下标 0 开始、直到下标 i 结束（含下标 i ）的那段字符。如果 word 中不存在字符 ch ，则无需进行任何操作。
例如，如果 word = "abcdefd" 且 ch = 'd' ，那么你应该 反转 从下标 0 开始、直到下标 3 结束（含下标 3 ）。结果字符串将会是 "dcbaefd" 。
返回 结果字符串 。
 */
class Solution2000 {
    public static void main(String[] args) {
        new Solution2000().reversePrefix("abcdefd", 'd');
    }

    public String reversePrefix(String word, char ch) {
        char[] ca = word.toCharArray();
        int idx = -1;
        for (int i = 0; i < ca.length; i++) {
            if (ch == ca[i]) {
                idx = i;
                break;
            }
        }
        if (idx == -1) {
            return word;
        }
        for (int left = 0, right = idx; left < right; left++, right--) {
            char c = ca[left];
            ca[left] = ca[right];
            ca[right] = c;
        }
        return new String(ca);
    }

}
