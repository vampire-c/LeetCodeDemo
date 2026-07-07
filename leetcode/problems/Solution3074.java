package leetcode.problems;

import java.util.Arrays;

/*
给你一个长度为 n 的数组 apple 和另一个长度为 m 的数组 capacity 。

一共有 n 个包裹，其中第 i 个包裹中装着 apple[i] 个苹果。同时，还有 m 个箱子，第 i 个箱子的容量为 capacity[i] 个苹果。

请你选择一些箱子来将这 n 个包裹中的苹果重新分装到箱子中，返回你需要选择的箱子的 最小 数量。

注意，同一个包裹中的苹果可以分装到不同的箱子中。
 */
class Solution3074 {

    public static void main(String[] args) {
        new Solution3074().minimumBoxes(new int[]{1, 3, 2}, new int[]{4, 3, 1, 5, 2});
    }

    public int minimumBoxes1(int[] apple, int[] capacity) {
        int sum = 0;
        for (int i : apple) sum += i;
        Arrays.sort(capacity);
        int m = capacity.length;
        int i = m - 1;
        while (sum > 0) {
            sum-=capacity[i--];
        }
        return m - 1 - i;

    }

    public int minimumBoxes(int[] apple, int[] capacity) {
        int sum = 0;
        for (int i : apple) sum += i;

        Arrays.sort(capacity);

        int ans = 0, s = 0;
        for (int i = capacity.length - 1; i >= 0; i--) {
            if (sum <= s) {
                break;
            }
            ans++;
            s += capacity[i];
        }
        return ans;
    }
}