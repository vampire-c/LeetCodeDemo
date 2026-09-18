package leetcode.problems;


class Solution0316 {
    public static void main(String[] args) {
        String s = "bcabc";
        new Solution0316().removeDuplicateLetters(s);
    }

    public String removeDuplicateLetters(String s) {
        char[] ca = s.toCharArray();
        int[] left = new int[26];
        for (char c : ca) {
            left[c - 'a']++; // 统计每个字母的出现次数
        }
        StringBuilder ans = new StringBuilder(26); // 当作栈
        boolean[] inAns = new boolean[26];
        for (char c : ca) {
            left[c - 'a']--;
            if (inAns[c - 'a']) { // ans 中不能有重复字母
                continue;
            }
            // 设 x = ans.charAt(ans.length() - 1)，
            // 如果 c < x，且右边还有 x，那么可以把 x 去掉，因为后面可以重新把 x 加到 ans 中
            while (!ans.isEmpty() && c < ans.charAt(ans.length() - 1) && left[ans.charAt(ans.length() - 1) - 'a'] > 0) {
                inAns[ans.charAt(ans.length() - 1) - 'a'] = false; // 标记栈顶不在 ans 中
                ans.deleteCharAt(ans.length() - 1);
            }
            ans.append(c); // 把 c 加到 ans 的末尾
            inAns[c - 'a'] = true; // 标记 c 在 ans 中
        }
        return ans.toString();
    }
}
