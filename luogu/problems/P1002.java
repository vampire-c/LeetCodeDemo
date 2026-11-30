package luogu.problems;


import java.util.Scanner;

public class P1002 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bx = sc.nextInt();
        int by = sc.nextInt();
        int hx = sc.nextInt();
        int hy = sc.nextInt();


        boolean[][] qipan = new boolean[bx + 2][by + 2];
        int[][] horseMove = {
                {0, 0}, {1, 2}, {2, 1}, {2, -1}, {1, -2},
                {-1, -2}, {-2, -1}, {-2, 1}, {-1, 2}
        };

        for (int[] ints : horseMove) {
            int x = hx + ints[0];
            int y = hy + ints[1];
            if (x >= 0 && x <= bx && y >= 0 && y <= by) {
                qipan[x + 1][y + 1] = true;
            }
        }

        long[][] dp = new long[bx + 2][by + 2];
        if (!qipan[1][1]) {
            dp[1][1] = 1;
        }
        for (int i = 1; i < bx + 1; i++) {
            for (int j = 1; j < by + 1; j++) {
                if (i == 1 && j == 1) {
                    continue;
                }
                if (qipan[i][j]) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        System.out.println(dp[bx + 1][by + 1]);

        sc.close();
    }

}
