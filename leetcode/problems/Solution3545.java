package leetcode.problems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
3545. 不同字符数量最多为 K 时的最少删除数
给你一个字符串 s（由小写英文字母组成）和一个整数 k。
你的任务是删除字符串中的一些字符（可以不删除任何字符），使得结果字符串中的 不同字符数量 最多为 k。
返回为达到上述目标所需删除的 最小 字符数量。
 */
class Solution3545 {
    public static void main(String[] args) {
        String s = "yyyzz";
        int k = 1;
        new Solution3545().minDeletion(s, k);
    }

    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }
        Arrays.sort(count);
        int ans = 0;
        for (int i = 0; i < 26 - k; i++) {
            ans += count[i];
        }
        return ans;
    }

    public int minDeletion1(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        char[] chars = s.toCharArray();
        for (char c : chars) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        Integer[] array = map.values().toArray(new Integer[0]);
        Arrays.sort(array);
        int ans = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            if (k-- > 0) {
                continue;
            }
            ans += array[i];
        }
        return ans;
    }
}
