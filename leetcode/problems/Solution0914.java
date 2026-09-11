package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
0914. 卡牌分组
给定一副牌，每张牌上都写着一个整数。
此时，你需要选定一个数字 X，使我们可以将整副牌按下述规则分成 1 组或更多组：
每组都有 X 张牌。
组内所有的牌上都写着相同的整数。
仅当你可选的 X >= 2 时返回 true。
 */
class Solution0914 {
    public static void main(String[] args) {
        int[] deck = {1, 2, 3, 4, 4, 3, 2, 1};
        new Solution0914().hasGroupsSizeX(deck);
    }

    public boolean hasGroupsSizeX(int[] deck) {
        int[] count = new int[10000];
        for (int c : deck) {
            count[c]++;
        }
        int g = -1;
        for (int i = 0; i < 10000; i++) {
            if (count[i] > 0) {
                if (g == -1) {
                    g = count[i];
                } else {
                    g = gcd(g, count[i]);
                }
            }
        }
        return g >= 2;
    }

    public int gcd(int x, int y) {
        return x == 0 ? y : gcd(y % x, x);
    }

    public boolean hasGroupsSizeX1(int[] deck) {
        int l = deck.length;
        int[] count = new int[10000];
        for (int c : deck) {
            count[c]++;
        }
        List<Integer> values = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            if (count[i] > 0) {
                values.add(count[i]);
            }
        }
        for (int i = 2; i <= l; i++) {
            if (l % i == 0) {
                boolean flag = true;
                for (Integer v : values) {
                    if (v % i != 0) {
                        flag = false;
                        break;
                    }
                }
                if (flag) {
                    return true;
                }
            }
        }
        return false;
    }

}
