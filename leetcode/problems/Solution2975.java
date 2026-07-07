package leetcode.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*
有一个大型的 (m - 1) x (n - 1) 矩形田地，其两个对角分别是 (1, 1) 和 (m, n) ，田地内部有一些水平栅栏和垂直栅栏，分别由数组 hFences 和 vFences 给出。

水平栅栏为坐标 (hFences[i], 1) 到 (hFences[i], n)，垂直栅栏为坐标 (1, vFences[i]) 到 (m, vFences[i]) 。

返回通过 移除 一些栅栏（可能不移除）所能形成的最大面积的 正方形 田地的面积，或者如果无法形成正方形田地则返回 -1。

由于答案可能很大，所以请返回结果对 109 + 7 取余 后的值。

注意：田地外围两个水平栅栏（坐标 (1, 1) 到 (1, n) 和坐标 (m, 1) 到 (m, n) ）以及两个垂直栅栏（坐标 (1, 1) 到 (m, 1) 和坐标 (1, n) 到 (m, n) ）所包围。这些栅栏 不能 被移除。
 */
class Solution2975 {

    public static void main(String[] args) {
        new Solution2975().maximizeSquareArea(4, 3, new int[]{2, 3}, new int[]{2});
    }

    public int maximizeSquareArea(int m, int n, int[] hFences, int[] vFences) {
        Set<Integer> hset = getSet(hFences, m);
        Set<Integer> vset = getSet(vFences, n);
        long ans = 0;
        for (Integer h : hset) {
            if (vset.contains(h)) {
                ans = Math.max(ans, h);
            }
        }

        return ans > 0 ? (int)((ans * ans) % 1000000007) : -1;
    }

    public Set<Integer> getSet(int[] fences, int l) {
        fences = Arrays.copyOf(fences, fences.length + 2);
        fences[fences.length - 1] = l;
        fences[fences.length - 2] = 1;
        Arrays.sort(fences);

        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < fences.length; i++) {
            for (int j = i + 1; j < fences.length; j++) {
                set.add(fences[j] - fences[i]);
            }
        }
        return set;
    }
}