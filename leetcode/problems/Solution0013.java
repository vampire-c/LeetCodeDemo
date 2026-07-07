package leetcode.problems;

import java.util.Map;

/*
罗马数字包含以下七种字符: I， V， X， L，C，D 和 M。

字符          数值
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
例如， 罗马数字 2 写做 II ，即为两个并列的 1 。12 写做 XII ，即为 X + II 。 27 写做  XXVII, 即为 XX + V + II 。

通常情况下，罗马数字中小的数字在大的数字的右边。但也存在特例，例如 4 不写做 IIII，而是 IV。数字 1 在数字 5 的左边，所表示的数等于大数 5 减小数 1 得到的数值 4 。同样地，数字 9 表示为 IX。这个特殊的规则只适用于以下六种情况：

I 可以放在 V (5) 和 X (10) 的左边，来表示 4 和 9。
X 可以放在 L (50) 和 C (100) 的左边，来表示 40 和 90。
C 可以放在 D (500) 和 M (1000) 的左边，来表示 400 和 900。
给定一个罗马数字，将其转换成整数。
 */
class Solution0013 {

    public static void main(String[] args) {
        new Solution0013().romanToInt("MCMXCIV");
    }

    Map<Character, Integer> map = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
    );

    public int romanToInt(String s) {
        char[] ca = s.toCharArray();
        int sl = s.length();
        int ans = 0;
        for (int i = 0; i < sl - 1; i++) {
            int x = map.get(ca[i]);
            int y = map.get(ca[i + 1]);
            ans += x < y ? -x : x;
        }
        return ans + map.get(ca[sl - 1]);
    }

    public int romanToInt1(String s) {
        int ans = 0;
        char[] ca = s.toCharArray();
        for (int i = ca.length - 1; i >= 0; i--) {
            char c = ca[i];
            switch (c) {
                case 'I' -> ans += 1 * (ans >= 5 ? -1 : 1);
                case 'V' -> ans += 5;
                case 'X' -> ans += 10 * (ans >= 50 ? -1 : 1);
                case 'L' -> ans += 50;
                case 'C' -> ans += 100 * (ans >= 500 ? -1 : 1);
                case 'D' -> ans += 500;
                case 'M' -> ans += 1000;
            }
        }
        return ans;
    }


}