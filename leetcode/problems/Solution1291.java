package leetcode.problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
我们定义「顺次数」为：每一位上的数字都比前一位上的数字大 1 的整数。
请你返回由 [low, high] 范围内所有顺次数组成的 有序 列表（从小到大排序）。
 */
class Solution1291 {
    public static void main(String[] args) {
        new Solution1291().sequentialDigits(1000, 13000);
        // new Solution1291().sequentialDigits(100, 300);
    }

    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> ans = new ArrayList<>();
        int x0 = 12;
        int pow10 = 10;
        for (int length = 2; x0 <= high; length++) {
            pow10 *= 10;
            int x = x0;
            for (int i = length; i <= 9 && x <= high; i++) {
                if (x >= low) {
                    ans.add(x);
                }
                x = x * 10 + i + 1 - (i + 1 - length) * pow10;
            }
            x0 = x0 * 10 + length + 1;
        }
        return ans;
    }

    public List<Integer> sequentialDigits2(int low, int high) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            int x = i;
            for (int j = i; j <= 9 && x < high; j++) {
                if (x > low) {
                    ans.add(x);
                }
                x = x * 10 + j + 1;
            }
        }
        Collections.sort(ans);
        return ans;
    }

    public List<Integer> sequentialDigits1(int low, int high) {
        String str = "123456789";
        List<Integer> ans = new ArrayList<>();
        int minLength = String.valueOf(low).length();
        int maxLength = String.valueOf(high).length();
        for (int l = minLength; l <= maxLength; l++) {
            for (int i = l; i <= str.length(); i++) {
                int x = Integer.parseInt(str.substring(i - l, i));
                if (x >= low && x <= high) {
                    ans.add(x);
                }
            }
        }
        return ans;
    }
}
