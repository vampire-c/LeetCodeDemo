package leetcode.problems;


class Solution2029 {
    public static void main(String[] args) {
        int[] stones = {5, 1, 2, 4, 3};
        new Solution2029().stoneGameIX(stones);
    }

    public boolean stoneGameIX(int[] stones) {
        int[] cnt = new int[3];
        for (int stone : stones) {
            cnt[stone % 3]++;
        }
        if (cnt[0] % 2 == 0) {
            return cnt[1] > 0 && cnt[2] > 0;
        }
        return Math.abs(cnt[1] - cnt[2]) > 2;
    }

    public boolean stoneGameIX1(int[] stones) {
        int[] cnt = new int[3];
        for (int stone : stones) {
            cnt[stone % 3]++;
        }
        int n = stones.length;
        // 交换cnt[1]和cnt[2]再调用check,相当于Alice第一回合移除了2
        return check(n, cnt.clone()) || check(n, new int[]{cnt[0], cnt[2], cnt[1]});
    }

    private boolean check(int n, int[] cnt) {
        if (cnt[1] == 0) {
            return false;
        }
        cnt[1]--;
        // 第一回合Alice移除1,后面两人交替移除1和2,中途可以插入cnt[0]个0
        int rounds = 1 + Math.min(cnt[1], cnt[2]) * 2 + cnt[0];
        if (cnt[1] > cnt[2]) { // 可以再移除一个1
            rounds++;
        }
        return rounds < n && rounds % 2 > 0;
    }
}
