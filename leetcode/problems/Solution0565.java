package leetcode.problems;

/*
索引从0开始长度为N的数组A，包含0到N - 1的所有整数。找到最大的集合S并返回其大小，其中 S[i] = {A[i], A[A[i]], A[A[A[i]]], ... }且遵守以下的规则。
假设选择索引为i的元素A[i]为S的第一个元素，S的下一个元素应该是A[A[i]]，之后是A[A[A[i]]]... 以此类推，不断添加直到S出现重复的元素。
 */
class Solution0565 {
    public static void main(String[] args) {
        int[] ints = {5, 4, 0, 3, 1, 6, 2};
        new Solution0565().arrayNesting(ints);
    }

    public int arrayNesting(int[] nums) {
        int l = nums.length;
        int ans = 0;
        boolean[] vis = new boolean[l];
        for (int i = 0; i < l; i++) {
            int cnt = 0;
            while (!vis[i]) {
                vis[i] = true;
                i = nums[i];
                cnt++;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }

    public int arrayNesting1(int[] nums) {
        int l = nums.length;
        int ans = 0;
        for (int i = 0; i < l; i++) {
            int cur = i;
            int cnt = 0;
            while (nums[cur] != -1) {
                cnt++;
                int temp = cur;
                cur = nums[cur];
                nums[temp] = -1;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }
}
