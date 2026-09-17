package leetcode.problems;

/*
1927. 求和游戏
Alice 和 Bob 玩一个游戏，两人轮流行动，Alice 先手 。
给你一个 偶数长度 的字符串 num ，每一个字符为数字字符或者 '?' 。每一次操作中，如果 num 中至少有一个 '?' ，那么玩家可以执行以下操作：
选择一个下标 i 满足 num[i] == '?' 。
将 num[i] 用 '0' 到 '9' 之间的一个数字字符替代。
当 num 中没有 '?' 时，游戏结束。
Bob 获胜的条件是 num 中前一半数字的和 等于 后一半数字的和。Alice 获胜的条件是前一半的和与后一半的和 不相等 。
比方说，游戏结束时 num = "243801" ，那么 Bob 获胜，因为 2+4+3 = 8+0+1 。如果游戏结束时 num = "243803" ，那么 Alice 获胜，因为 2+4+3 != 8+0+3 。
在 Alice 和 Bob 都采取 最优 策略的前提下，如果 Alice 获胜，请返回 true ，如果 Bob 获胜，请返回 false 。
林火 吕木 X木 悠风 X水 X冰 影影 石土 雯媚
 */
class Solution1927 {
    public static void main(String[] args) {
        String num = "5023";
        new Solution1927().sumGame(num);
    }

    public boolean sumGame(String num) {
        char[] ca = num.toCharArray();
        int n = ca.length;
        int d = 0;
        for (int i = 0; i < n; i++) {
            int x = ca[i] == '?' ? 9 : (ca[i] - '0') * 2;
            d += i < n / 2 ? x : -x;
        }
        return d != 0;
    }

    public boolean sumGame1(String num) {
        int n = num.length();
        int[] left = calc(num.substring(0, n / 2));
        int[] right = calc(num.substring(n / 2));
        int ql = left[0], sumL = left[1];
        int qr = right[0], sumR = right[1];
        return (ql + qr) % 2 > 0 || (ql - qr) / 2 * 9 != sumR - sumL;
    }

    private int[] calc(String s) {
        int q = 0;
        int sum = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '?') {
                q++;
            } else {
                sum += ch - '0';
            }
        }
        return new int[]{q, sum};
    }
}
