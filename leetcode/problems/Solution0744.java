package leetcode.problems;

import java.util.Arrays;

/*
744. 寻找比目标字母大的最小字母
给你一个字符数组 letters，该数组按 非递减顺序 排序，以及一个字符 target。letters 里至少有两个不同的字符。
返回 letters 中大于 target 的最小的字符。如果不存在这样的字符，则返回 letters 的第一个字符。
 */
class Solution0744 {
    public static void main(String[] args) {
        char[] letters = new char[]{'c', 'f', 'j'};
        char target = 'c';
        new Solution0744().nextGreatestLetter(letters, target);
    }

    public char nextGreatestLetter(char[] letters, char target) {
        int i = Arrays.binarySearch(letters, (char) (target + 1));
        if (i < 0) {
            // letters 中没有 target + 1
            // 根据 Arrays.binarySearch 的文档, ~i 是第一个大于 target 的字母的下标
            i = ~i;
        }
        return i < letters.length ? letters[i] : letters[0];
    }

    public char nextGreatestLetter2(char[] letters, char target) {
        int n = letters.length;
        int left = -1;
        int right = n;
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (letters[mid] > target) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right < n ? letters[right] : letters[0];
    }

    public char nextGreatestLetter1(char[] letters, char target) {
        char ans = letters[0];
        for (char ch : letters) {
            if (ch > target) {
                ans = ch;
                break;
            }
        }
        return ans;
    }
}
