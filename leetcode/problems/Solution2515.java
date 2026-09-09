package leetcode.problems;

/*
给你一个下标从 0 开始的 环形 字符串数组 words 和一个字符串 target 。环形数组 意味着数组首尾相连。
形式上， words[i] 的下一个元素是 words[(i + 1) % n] ，而 words[i] 的前一个元素是 words[(i - 1 + n) % n] ，其中 n 是 words 的长度。
从 startIndex 开始，你一次可以用 1 步移动到下一个或者前一个单词。
返回到达目标字符串 target 所需的最短距离。如果 words 中不存在字符串 target ，返回 -1 。
 */
class Solution2515 {
    public static void main(String[] args) {
        String[] words = new String[]{"hello", "i", "am", "leetcode", "hello"};
        String target = "hello";
        int startIndex = 1;
        new Solution2515().closestTarget(words, target, startIndex);
    }

    public int closestTarget1(String[] words, String target, int startIndex) {
        int n = words.length;
        for (int k = 0; k <= n / 2; k++) {
            if (   words[(startIndex - k + n) % n].equals(target) ||
                    words[(startIndex + k) % n].equals(target)   ) {
                return k;
            }
        }
        return -1;
    }

    public int closestTarget(String[] words, String target, int startIndex) {
        int n = words.length;
        int ans = n;
        for (int i = 0; i < n; i++) {
            if (words[i].equals(target)) {
                int d = Math.abs(i - startIndex);
                ans = Math.min(ans, Math.min(d, n - d));
            }
        }
        return ans == n ? -1 : ans;
    }
}
