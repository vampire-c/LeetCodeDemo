package leetcode.problems;

/*
给你一个字符串数组 words，其中每个字符串表示一个由小写英文字母组成的单词。
同时给你一个长度为 26 的整数数组 weights，其中 weights[i] 表示第 i 个小写英文字母的权重。
单词的 权重 定义为其所有字符权重的 总和。
对于每个单词，将其权重对 26 取模，并将结果按字母倒序映射到一个小写英文字母（0 -> 'z', 1 -> 'y', ..., 25 -> 'a'）。
返回一个由所有单词映射后的字符按顺序连接而成的字符串。
 */
/*
唐韵，许纹，杨淑云，郑怡凝，江漓，董晶，夏霜，
 */

class Solution3838 {
    public static void main(String[] args) {
        String[] words = new String[]{"abcd", "def", "xyz"};
        int[] weights = new int[]
                {
                        5, 3, 12, 14, 1, 2, 3, 2, 10, 6,
                        6, 9, 7, 8, 7, 10, 8, 9, 6, 9,
                        9, 8, 3, 7, 7, 2
                };
        new Solution3838().mapWordWeights(words, weights);
    }

    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder ans = new StringBuilder(words.length);
        for (String word : words) {
            int s = 0;
            for (int i = 0; i < word.length(); i++) {
                s += weights[word.charAt(i) - 'a'];
            }
            ans.append((char) ('z' - s % 26));
        }
        return ans.toString();
    }

    public String mapWordWeights1(String[] words, int[] weights) {
        int l = words.length;
        char[] ans = new char[l];
        for (int i = 0; i < l; i++) {
            int sum = 0;
            for (char c : words[i].toCharArray()) {
                sum += weights[c - 'a'];
            }
            ans[i] = (char) ('z' - sum % 26);
        }
        return new String(ans);
    }
}
