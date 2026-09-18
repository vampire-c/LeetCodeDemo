package leetcode.problems;

/*
1081. 不同字符的最小子序列
返回 s 字典序最小的子序列，该子序列包含 s 的所有不同字符，且只包含一次。
 */
class Solution1081 {
    public static void main(String[] args) {
        String s = "bcabc";
        new Solution1081().smallestSubsequence(s);
    }

    public String smallestSubsequence(String s) {
        char[] ca = s.toCharArray();
        int[] left = new int[26];
        for (char c : ca) {
            left[c - 'a']++;
            // 统计每个字母的出现次数
        }
        StringBuilder ans = new StringBuilder(26); // 当作栈
        boolean[] inAns = new boolean[26];
        for (char c : ca) {
            left[c - 'a']--;
            if (inAns[c - 'a']) { // ans中不能有重复字母
                continue;
            }
            // 设x=ans.charAt(ans.length()-1),
            // 如果c<x,且右边还有x,那么可以把x去掉,因为后面可以重新把x加到ans中
            while (!ans.isEmpty() && c < ans.charAt(ans.length() - 1) && left[ans.charAt(ans.length() - 1) - 'a'] > 0) {
                inAns[ans.charAt(ans.length() - 1) - 'a'] = false; // 标记栈顶不在ans中
                ans.deleteCharAt(ans.length() - 1);
            }
            ans.append(c); // 把c加到ans的末尾
            inAns[c - 'a'] = true; // 标记c在ans中
        }
        return ans.toString();
    }
}
