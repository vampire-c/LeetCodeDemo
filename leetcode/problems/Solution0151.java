package leetcode.problems;


class Solution0151 {
    public static void main(String[] args) {
        // String s = " the sky is blue ";
        String s = "a good   example";
        new Solution0151().reverseWords(s);
    }

    public String reverseWords(String s) {
        s = s.trim();
        if (s.isEmpty()) {
            return "";
        }
        String[] split = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = split.length - 1; i >= 0; i--) {
            if (split[i].isEmpty()) {
                continue;
            }
            sb.append(split[i]).append(" ");
        }
        return sb.toString().trim();
    }
}
