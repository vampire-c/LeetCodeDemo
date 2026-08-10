package leetcode.problems;


class Solution0806 {
    public static void main(String[] args) {
        int[] ints = {10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10};
        String s = "abcdefghijklmnopqrstuvwxyz";
        new Solution0806().numberOfLines(ints, s);
    }

    public int[] numberOfLines(int[] widths, String s) {
        int lines = 1;
        int width = 0;
        for (int i = 0; i < s.length(); i++) {
            int need = widths[s.charAt(i) - 'a'];
            width += need;
            if (width > 100) {
                lines++;
                width = need;
            }
        }
        return new int[]{lines, width};
    }

}
