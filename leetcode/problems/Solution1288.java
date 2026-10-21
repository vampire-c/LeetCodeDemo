package leetcode.problems;

import java.util.Arrays;

/*
1288. 删除被覆盖区间
给你一个区间列表，请你删除列表中被其他区间所覆盖的区间。
只有当 c <= a 且 b <= d 时，我们才认为区间 [a,b) 被区间 [c,d) 覆盖。
在完成所有删除操作后，请你返回列表中剩余区间的数目。
 */
class Solution1288 {
    public static void main(String[] args) {
        int[][] intervals = new int[][]{{1, 4}, {3, 6}, {2, 8}};
        new Solution1288().removeCoveredIntervals(intervals);
    }

    public int removeCoveredIntervals(int[][] intervals) {
        // 按区间左端点从小到大排序
        // 区间左端点相同时, 按区间右端点从大到小排序, 这样会先遍历大区间, 再遍历被大区间覆盖的小区间
        Arrays.sort(intervals, (a, b) -> a[0] != b[0] ? a[0] - b[0] : b[1] - a[1]);


        int ans = 0;
        int maxRight = 0; // 已遍历相同中的最大右端点
        for (int[] p : intervals) {
            // 由于区间左端点是从小到大排序的, 已遍历区间的左端点都 <= 当前区间的左端点
            // 如果当前区间右端点 <= maxRight, 说明当前区间被另一个区间覆盖, 否则没被覆盖
            if (p[1] > maxRight) {
                maxRight = p[1];
                ans++; // 当前区间没被覆盖
            }
        }
        return ans;
    }
}
