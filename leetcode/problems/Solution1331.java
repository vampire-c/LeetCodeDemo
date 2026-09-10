package leetcode.problems;

import java.util.*;

/*
给你一个整数数组 arr ，请你将数组中的每个元素替换为它们排序后的序号。
序号代表了一个元素有多大。序号编号的规则如下：
序号从 1 开始编号。
一个元素越大，那么序号越大。如果两个元素相等，那么它们的序号相同。
每个数字的序号都应该尽可能地小。
 */
class Solution1331 {
    public static void main(String[] args) {
        int[] arr = new int[]{40, 10, 20, 30, 10};
        new Solution1331().arrayRankTransform(arr);
    }

    public int[] arrayRankTransform(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : arr) {
            map.put(i, 0);
        }
        int[] ints = new int[map.size()];
        int x = 0;
        for (Integer s : map.keySet()) {
            ints[x++] = s;
        }
        Arrays.sort(ints);
        for (int i = 0; i < ints.length; i++) {
            map.put(ints[i], i + 1);
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = map.get(arr[i]);
        }
        return arr;
    }

    public int[] arrayRankTransform2(int[] arr) {
        // 排序
        int[] sortedArr = arr.clone();
        Arrays.sort(sortedArr);

        // 去重的同时构建哈希表
        Map<Integer, Integer> rank = HashMap.newHashMap(sortedArr.length);
        // 预分配空间
        for (int i = 0; i < sortedArr.length; i++) {
            if (i == 0 || sortedArr[i] != sortedArr[i - 1]) {
                rank.put(sortedArr[i], rank.size() + 1);
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rank.get(arr[i]);
        }
        return arr;
    }

    public int[] arrayRankTransform1(int[] arr) {
        // 排序
        int[] sortedArr = arr.clone();
        Arrays.sort(sortedArr);

        int m = 0;
        for (int x : sortedArr) {
            if (m == 0 || x != sortedArr[m - 1]) {
                sortedArr[m++] = x;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            // 二分得到编号
            arr[i] = Arrays.binarySearch(sortedArr, 0, m, arr[i]) + 1;
        }
        return arr;
    }
}
