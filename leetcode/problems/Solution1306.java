package leetcode.problems;

/*
给定一个非负整数数组 arr，你最开始位于该数组的起始下标 start 处。当你位于下标 i 处时，你可以跳到 i + arr[i] 或者 i - arr[i]。
请你判断自己是否能够跳到对应元素值为 0 的 任一 下标处。
注意，不管是什么情况下，你都无法跳到数组之外。
 */
class Solution1306 {
    public static void main(String[] args) {
        int[] arr = new int[]{4, 2, 3, 0, 3, 1, 2};
        int start = 5;
        new Solution1306().canReach(arr,start);
    }

    public boolean canReach(int[] arr, int start) {
        int n = arr.length;
        boolean[] vis = new boolean[n];
        return dfs(start, arr, vis);
    }

    private boolean dfs(int i, int[] arr, boolean[] vis) {
        if (i < 0 || i >= vis.length || vis[i]) {
            // 出界，或者之前访问过
            return false;
        }
        if (arr[i] == 0) {
            // 找到了
            return true;
        }
        vis[i] = true;
        // 避免重复访问
        return dfs(i + arr[i], arr, vis) || dfs(i - arr[i], arr, vis);
    }
}
