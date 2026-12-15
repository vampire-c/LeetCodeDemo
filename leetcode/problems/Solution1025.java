package leetcode.problems;

/*
1025. 除数博弈
爱丽丝和鲍勃一起玩游戏，他们轮流行动。爱丽丝先手开局。
最初，黑板上有一个数字 n 。在每个玩家的回合，玩家需要执行以下操作：
  选出任一整数 x，满足 0 < x < n 且 n % x == 0 。
  用 n - x 替换黑板上的数字 n 。
如果玩家无法执行这些操作，就会输掉游戏。
只有在爱丽丝在游戏中取得胜利时才返回 true 。假设两个玩家都以最佳状态参与游戏。
 */
class Solution1025 {
    public static void main(String[] args) {
        int n = 2;
        new Solution1025().divisorGame(n);
    }

    public boolean divisorGame(int n) {
        return n % 2 == 0;
    }

    public boolean divisorGame1(int n) {
        boolean[] f = new boolean[n + 5];
        f[1] = false;
        f[2] = true;
        for (int i = 3; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                if ((i % j) == 0 && !f[i - j]) {
                    f[i] = true;
                    break;
                }
            }
        }
        return f[n];
    }
}
