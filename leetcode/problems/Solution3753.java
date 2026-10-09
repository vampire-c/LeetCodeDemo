package leetcode.problems;

/*
3753. 范围内总波动值 II
给你两个整数 num1 和 num2，表示一个 闭 区间 [num1, num2]。
一个数字的 波动值 定义为该数字中 峰 和 谷 的总数：
如果一个数位 严格大于 其两个相邻数位，则该数位为 峰。
如果一个数位 严格小于 其两个相邻数位，则该数位为 谷。
数字的第一个和最后一个数位 不能 是峰或谷。
任何少于 3 位的数字，其波动值均为 0。
返回范围 [num1, num2] 内所有数字的波动值之和。
 */
class Solution3753 {
    public static void main(String[] args) {
        long num1 = 120;
        long num2 = 130;
        new Solution3753().totalWaviness(num1, num2);
    }

    public long totalWaviness(long num1, long num2) {
        return calc(num2) - calc(num1 - 1);
    }

    // 计算 [1,n] 中的整数的波动值之和
    private long calc(long n) {
        long ans = 0;

        // 把整数划分成5段: prefix | l | m | r | suffix
        // 从低到高枚举 (l, m, r) 的位置, 计算 (l, m, r) 对答案的贡献
        for (long pow10 = 1; n >= pow10 * 100; pow10 *= 10) {
            long maxPrefix = n / (pow10 * 1000);
            long n2 = n / pow10;
            long L = (int) (n2 / 100 % 10);
            long M = (int) (n2 / 10 % 10);
            long R = (int) (n2 % 10);

            // 1. prefix < maxPrefix 时, 低位不受约束
            // 但 prefix = 0 且 l = 0 的情况是不合法的, 需要减掉
            long cnt = maxPrefix * 570 - 45; // 先不与 pre10 相乘

            // 2. prefix = maxPrefix 且 l < L
            cnt += (121 + L * 15 - L * L) * L / 3;

            // 3. prefix = maxPrefix 且 l = L 且 m < M
            cnt += (L + M) * Math.max(M - L - 1, 0) / 2; // 峰
            cnt += (19 - Math.min(L, M)) * Math.min(L, M) / 2; // 谷

            // 4. prefix = maxPrefix 且 l = L 且 m = M 且 r < R
            if (L < M) { // 只能是峰
                cnt += Math.min(M, R);
            } else if (L > M) { // 只能是谷
                cnt += Math.max(R - M - 1, 0);
            }

            // 到此为止, suffix 可以随便填, 有 pow10 钟填法
            ans += cnt * pow10;

            // 5. prefix = maxPrefix 且 l = L 且 m = M 且 r = R
            if ((L - M) * (M - R) < 0) { // 峰或谷
                long maxSuffix = n % pow10;
                ans += maxSuffix + 1; // suffix 可以填 [0, maxSuffix] 中的任意整数
            }
        }
        return ans;
    }

    public long totalWaviness2(long num1, long num2) {
        char[] lowS = Long.toString(num1).toCharArray();
        char[] highS = Long.toString(num2).toCharArray();
        int n = highS.length;
        long[][][][] memo = new long[n][3][10][];
        return dfs2(0, 0, 0, true, true, lowS, highS, memo)[0];
    }

    // dfs 返回两个数: 子树波动值总和, 子树合法数字个数
    private long[] dfs2(int i, int lastCmp, int lastDigit, boolean limitLow, boolean limitHigh, char[] lowS, char[] highS, long[][][][] memo) {
        if (i == highS.length) {
            return new long[]{0, 1}; // 本题无特殊约束, 能递归到终点的都是合法数字
        }
        if (!limitLow && !limitHigh && memo[i][lastCmp + 1][lastDigit] != null) {
            return memo[i][lastCmp + 1][lastDigit];
        }
        int diffLh = highS.length - lowS.length;
        int lo = limitLow && i >= diffLh ? lowS[i - diffLh] - '0' : 0;
        int hi = limitHigh ? highS[i] - '0' : 9;
        long wavinessSum = 0;
        long numCnt = 0;
        boolean isNum = !limitLow || i > diffLh; // 前面是否填过数字
        for (int d = lo; d <= hi; d++) {
            // 当前填的数不是最高位, cmp 才有意义
            int cmp = isNum ? Long.compare(d, lastDigit) : 0;
            long[] sub = dfs2(i + 1, cmp, d, limitLow && d == lo, limitHigh && d == hi, lowS, highS, memo);
            wavinessSum += sub[0]; // 累加子树的波动值
            numCnt += sub[1]; // 累加子树的合法数字个数
            if (cmp * lastCmp < 0) { // 形成了一个峰和谷
                wavinessSum += sub[1]; // 这个峰谷会出现在 sub[1] 个数字中
            }
        }
        long[] res = new long[]{wavinessSum, numCnt};
        if (!limitLow && !limitHigh) {
            memo[i][lastCmp + 1][lastDigit] = res;
        }
        return res;
    }


    public long totalWaviness1(long num1, long num2) {
        char[] lowS = Long.toString(num1).toCharArray();
        char[] highS = Long.toString(num2).toCharArray();
        int n = highS.length;
        long[][][][] memo = new long[n][n - 1][3][10]; // 一个数至多包含 n-2 个峰或谷
        return dfs1(0, 0, 0, 0, true, true, lowS, highS, memo);
    }

    private long dfs1(int i, int waviness, int lastCmp, int lastDigit, boolean limitLow, boolean limitHigh, char[] lowS, char[] highS, long[][][][] memo) {
        if (i == highS.length) {
            return waviness;
        }
        if (!limitLow && !limitHigh && memo[i][waviness][lastCmp + 1][lastDigit] > 0) {
            return memo[i][waviness][lastCmp + 1][lastDigit] - 1;
        }
        int diffLh = highS.length - lowS.length;
        int lo = limitLow && i >= diffLh ? lowS[i - diffLh] - '0' : 0;
        int hi = limitHigh ? highS[i] - '0' : 9;
        long res = 0;
        boolean isNum = !limitLow || i > diffLh; // 前面是否填过数字
        for (int d = lo; d <= hi; d++) {
            // 当前填的数不是最高位, cmp 才有意义
            int cmp = isNum ? Integer.compare(d, lastDigit) : 0;
            int w = waviness + (cmp * lastCmp < 0 ? 1 : 0);
            res += dfs1(i + 1, w, cmp, d, limitLow && d == lo, limitHigh && d == hi, lowS, highS, memo);
        }
        if (!limitLow && !limitHigh) {
            memo[i][waviness][lastCmp + 1][lastDigit] = res + 1;
        }
        return res;
    }
}
