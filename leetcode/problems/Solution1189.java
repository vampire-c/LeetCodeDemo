package leetcode.problems;


import java.util.HashMap;
import java.util.Map;

/*
给你一个字符串 text，你需要使用 text 中的字母来拼凑尽可能多的单词 "balloon"（气球）。
字符串 text 中的每个字母最多只能被使用一次。请你返回最多可以拼凑出多少个单词 "balloon"。
 */
class Solution1189 {
    public static void main(String[] args) {
        // String s = "nlaebolko";
        String s = "loonbalxballpoon";
        new Solution1189().maxNumberOfBalloons(s);
    }

    public int maxNumberOfBalloons(String text) {
        int[] cnt = new int['z' + 1];
        for (char c : text.toCharArray()) {
            cnt[c]++;
        }
        return min(cnt['a'], cnt['b'], cnt['l'] / 2, cnt['o'] / 2, cnt['n']);
    }

    private int min(int... nums) {
        int res = nums[0];
        for (int num : nums) {
            res = Math.min(res, num);
        }
        return res;
    }

    public int maxNumberOfBalloons1(String text) {
        String s = "balloon";
        Map<Character, Integer> target = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            target.merge(s.charAt(i), 1, Integer::sum);
        }

        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < text.length(); i++) {
            map.merge(text.charAt(i), 1, Integer::sum);
        }

        int ans = 0;
        boolean b = true;
        while (b) {
            for (Map.Entry<Character, Integer> e : target.entrySet()) {
                Character k = e.getKey();
                Integer v = e.getValue();
                if (map.containsKey(k) && map.get(k) > 0) {
                    map.put(k, map.get(k) - v);
                } else {
                    b = false;
                    break;
                }
            }
            ans++;
        }
        return ans - 1;
    }
}
