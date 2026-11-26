package leetcode.problems;

/*
3360. 移除石头游戏
Alice 和 Bob 在玩一个游戏，他们俩轮流从一堆石头中移除石头，Alice 先进行操作。
  Alice 在第一次操作中移除 恰好 10 个石头。
  接下来的每次操作中，每位玩家移除的石头数 恰好 为另一位玩家上一次操作的石头数减 1 。
第一位没法进行操作的玩家输掉这个游戏。
给你一个正整数 n 表示一开始石头的数目，如果 Alice 赢下这个游戏，请你返回 true ，否则返回 false 。
 */
class Solution3360 {
    public static void main(String[] args) {
        int n = 19;
        new Solution3360().canAliceWin(n);
    }

    public boolean canAliceWin(int n) {
        int x = (21 - (int) Math.ceil(Math.sqrt(441 - n * 8))) / 2;
        return x % 2 > 0;
    }

    public boolean canAliceWin2(int n) {
        int pick = 10;
        while (n >= pick) {
            n -= pick;
            pick--;
        }
        return (10 - pick) % 2 > 0;
    }

    public boolean canAliceWin1(int n) {
        boolean flag = false;
        for (int i = 10; i > 0; i--) {
            if (n >= i) {
                if (flag) {
                    n -= i;
                    flag = false;
                } else if (!flag) {
                    n -= i;
                    flag = true;
                }
            } else {
                break;
            }
        }
        return flag;
    }
}
