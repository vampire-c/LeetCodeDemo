package leetcode.problems;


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
