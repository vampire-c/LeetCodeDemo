package leetcode.problems;

/*
709. 转换成小写字母
给你一个字符串 s ，将该字符串中的大写字母转换成相同的小写字母，返回新的字符串。
 */
class Solution0709 {
    public static void main(String[] args) {
        String s = "Hello";
        new Solution0709().toLowerCase(s);
    }

    public String toLowerCase(String s) {
        return s.toLowerCase();
    }

    public String toLowerCase2(String s) {
        int diff = 'a' - 'A';
        char[] array = s.toCharArray();
        for (int i = 0; i < array.length; i++) {
            char ch = array[i];
            if ('A' <= ch && ch <= 'Z') {
                array[i] |= diff;
            }
        }
        return new String(array);
    }

    public String toLowerCase1(String s) {
        int diff = 'a' - 'A';
        char[] array = s.toCharArray();
        for (int i = 0; i < array.length; i++) {
            char c = array[i];
            if (c >= 'A' && c <= 'Z') {
                array[i] = (char) (c + diff);
            }
        }
        return new String(array);
    }

}
