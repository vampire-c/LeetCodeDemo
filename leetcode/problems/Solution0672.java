package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
672. 灯泡开关 Ⅱ
房间中有 n 只已经打开的灯泡，编号从 1 到 n 。墙上挂着 4 个开关 。
这 4 个开关各自都具有不同的功能，其中：
  开关 1 ：反转当前所有灯的状态（即开变为关，关变为开）
  开关 2 ：反转编号为偶数的灯的状态（即 0, 2, 4, ...）
  开关 3 ：反转编号为奇数的灯的状态（即 1, 3, ...）
  开关 4 ：反转编号为 j = 3k + 1 的灯的状态，其中 k = 0, 1, 2, ...（即 1, 4, 7, 10, ...）
你必须 恰好 按压开关 presses 次。每次按压，你都需要从 4 个开关中选出一个来执行按压操作。
给你两个整数 n 和 presses ，执行完所有按压之后，返回 不同可能状态 的数量。
 */
class Solution0672 {
    public static void main(String[] args) {
        int n = 1;
        int presses = 1;
        new Solution0672().flipLights(n, presses);
    }

    public int flipLights(int n, int presses) {
        int mask = (1 << Math.min(9, n)) - 1;
        int[] flips = {0b111111 & mask, 0b101010 & mask, 0b010101 & mask, 0b001001 & mask};

        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < (1 << flips.length); i++) {
            int k = Integer.bitCount(i);
            if (k <= presses && (presses - k) % 2 == 0) {
                int state = 0;
                for (int j = 0; j < flips.length; j++) {
                    if ((i >> j & 1) > 0) {
                        state ^= flips[j];
                    }
                }
                set.add(state);
            }
        }

        return set.size();
    }

    public int flipLights1(int n, int presses) {
        if (presses == 0) {
            return 1;
        }
        if (n == 1) {
            return 2;
        } else if (n == 2) {
            if (presses == 1) {
                return 3;
            } else {
                return 4;
            }
        } else {
            if (presses == 1) {
                return 4;
            } else {
                if (presses == 2) {
                    return 7;
                } else {
                    return 8;
                }
            }
        }
    }
}
