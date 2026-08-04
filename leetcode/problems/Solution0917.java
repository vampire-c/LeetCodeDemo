package leetcode.problems;


import java.util.ArrayList;
import java.util.List;

/*
给你一个字符串 s ，根据下述规则反转字符串：
所有非英文字母保留在原有位置。
所有英文字母（小写或大写）位置反转。
返回反转后的 s 。
 */
class Solution0917 {
    public static void main(String[] args) {
        // String s = "ab-cd";
        // String s = "a-bC-dEf-ghIj";
        String s = "Test1ng-Leet=code-Q!";
        new Solution0917().reverseOnlyLetters(s);
    }

    public String reverseOnlyLetters(String s) {
        int l = s.length();
        char[] ca = s.toCharArray();
        int left = 0, right = l - 1;
        while (true) {
            while (left < right && !Character.isLetter(s.charAt(left))) {
                left++;
            }
            while (right > left && !Character.isLetter(s.charAt(right))) {
                right--;
            }
            if (left >= right) {
                break;
            }
            swap(ca, left, right);
            left++;
            right--;
        }
        return new String(ca);
    }

    private void swap(char[] ca, int left, int right) {
        char temp = ca[left];
        ca[left] = ca[right];
        ca[right] = temp;
    }

    public String reverseOnlyLetters1(String s) {
        int l = s.length();
        char[] ca = s.toCharArray();
        List<Character> list = new ArrayList<>();
        for (int i = 0; i < l; i++) {
            char c = ca[i];
            if (c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z') {
                list.addFirst(c);
                ca[i] = '\\';
            }
        }
        for (int i = 0, j = 0; i < ca.length; i++) {
            if (ca[i] == '\\') {
                ca[i] = list.get(j);
                j++;
            }
        }
        return new String(ca);
    }
}
