package leetcode.problems;

/*
街上有 n 栋房子整齐地排成一列，每栋房子都粉刷上了漂亮的颜色。给你一个下标从 0 开始且长度为 n 的整数数组 colors ，其中 colors[i] 表示第  i 栋房子的颜色。
返回 两栋 颜色 不同 房子之间的 最大 距离。
第 i 栋房子和第 j 栋房子之间的距离是 abs(i - j) ，其中 abs(x) 是 x 的绝对值。
 */
class Solution2078 {
    public static void main(String[] args) {
        int[] colors = new int[]{1, 1, 1, 6, 1, 1, 1};
        new Solution2078().maxDistance(colors);
    }

    public int maxDistance(int[] colors) {
        int n = colors.length;
        int c = colors[0];
        if (c != colors[n - 1]) {
            return n - 1;
        }

        // 找最右边的颜色不等于c的房子
        // 题目保证至少有两栋颜色不同的房子
        int r = n - 2;
        while (colors[r] == c) {
            r--;
        }

        // 找最左边的颜色不等于c的房子
        int l = 1;
        while (colors[l] == c) {
            l++;
        }
        return Math.max(r, n - 1 - l);
    }
}
