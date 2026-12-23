package leetcode.problems;

/*
4146. 切换和衰减惩罚下的最大得分 I
给你一个大小为 n x 3 的二维整数数组 events，一个 3 x 3 的整数矩阵 transitionCost，以及一个长度为 3 的整数数组 decay。
一共有 n 个时间步骤，编号为 0 到 n - 1。在每一个步骤中，你 恰好处于 3 个状态中的一个，分别标记为 0、1 和 2。在步骤 i 处于状态 s 可以获得 events[i][s] 分。
步骤 0 的状态由你自由选择，且不需要支付任何代价。
对于从 1 到 n - 1 的每个步骤 i，设 prev 为步骤 i - 1 的状态，cur 为步骤 i 的状态。你必须在步骤 i 支付 恰好一种 惩罚：
  如果 cur != prev，你需要支付 transitionCost[prev][cur]。
  如果 cur == prev，你需要支付 decay[cur] * k，其中 k 是满足步骤 i - k 到步骤 i - 1 全部 处于状态 cur 的 最大 整数。
你的 得分 是获得的所有分数 减去 支付的所有 惩罚 的总和。
返回你能获得的 最大 得分。
请注意，transitionCost 不一定是 对称 的。
 */
class Solution4146 {
    public static void main(String[] args) {
        int[][] events = new int[][]{{9, 2, 1}, {8, 3, 1}, {2, 7, 1}, {9, 2, 1}};
        int[][] transitionCost = new int[][]{{0, 1, 6}, {1, 0, 6}, {6, 6, 0}};
        int[] decay = new int[]{4, 1, 1};
        new Solution4146().maxScore(events, transitionCost, decay);
    }

    public long maxScore1(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;
        long[][] s = new long[n + 1][3];
        long[][] f = new long[n][3];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                s[i + 1][j] = s[i][j] + events[i][j];
                long res = Long.MIN_VALUE;
                for (int x = 0; x <= i; x++) {
                    long r = s[i + 1][j] - s[x][j] - (long) (i - x) * (i - x + 1) / 2 * decay[j];
                    if (x > 0) {
                        long mx = Long.MIN_VALUE;
                        for (int p = 0; p < 3; p++) {
                            if (p != j) {
                                mx = Math.max(mx, f[x - 1][p] - transitionCost[p][j]);
                            }
                        }
                        r += mx;
                    }
                    res = Math.max(res, r);
                }
                f[i][j] = res;
            }
        }
        return Math.max(Math.max(f[n - 1][0], f[n - 1][1]), f[n - 1][2]);
    }


    private static class Vec {
        long x;
        long y;

        Vec(long x, long y) {
            this.x = x;
            this.y = y;
        }
    }

    private Vec sub(Vec a, Vec b) {
        return new Vec(a.x - b.x, a.y - b.y);
    }

    private long dot(Vec a, Vec b) {
        return a.x * b.x + a.y * b.y;
    }

    private long det(Vec a, Vec b) {
        return a.x * b.y - a.y * b.x;
    }

    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;
        long[][] s = new long[n + 1][3];
        long[][] f = new long[n][3];
        Vec[][] qs = new Vec[3][n];
        int[] head = new int[3];
        int[] tail = new int[3];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                s[i + 1][j] = s[i][j] + events[i][j];
                long g = 0;
                if (i > 0) {
                    g = Long.MIN_VALUE;
                    for (int p = 0; p < 3; p++) {
                        if (p != j) {
                            g = Math.max(g, f[i - 1][p] - transitionCost[p][j]);
                        }
                    }
                }

                long d = decay[j];
                Vec v = new Vec(d * i, g - s[i][j] - d * i * (i - 1) / 2);
                Vec[] q = qs[j];
                while (tail[j] - head[j] > 1 && det(sub(q[tail[j] - 1], q[tail[j] - 2]), sub(v, q[tail[j] - 1])) >= 0) {
                    tail[j]--;
                }
                q[tail[j]++] = v;

                Vec p = new Vec(i, 1);
                while (tail[j] - head[j] > 1 && dot(p, q[head[j]]) <= dot(p, q[head[j] + 1])) {
                    head[j]++;
                }
                f[i][j] = s[i + 1][j] - d * i * (i + 1) / 2 + dot(p, q[head[j]]);

            }
        }

        return Math.max(Math.max(f[n - 1][0], f[n - 1][1]), f[n - 1][2]);
    }

}


