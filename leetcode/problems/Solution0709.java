package leetcode.problems;

/*
给你一个字符串 s ，将该字符串中的大写字母转换成相同的小写字母，返回新的字符串。
 */
class Solution0709 {
    public static void main(String[] args) {
        new Solution0709().toLowerCase1("Hello");
    }

    public String toLowerCase1(String s) {
        char[] array = s.toCharArray();
        for (int i = 0; i < array.length; i++) {
            char c = array[i];
            if (c >= 'A' && c <= 'Z') {
                array[i] = (char) (c + 32);
            }
        }
        return new String(array);
    }

    public String toLowerCase(String s) {
        return s.toLowerCase();
    }

}
