package leetcode.problems;

/*
3964. 照亮道路的最少灯泡数
给你一个长度为 n 的整数数组 lights，表示一条路上从 0 到 n - 1 有 n 个位置。
对于每个位置 i：
  如果 lights[i] = v，其中 v > 0，则在位置 i 有一个正常工作的灯泡，它 照亮 从 max(0, i - v) 到 min(n - 1, i + v)（包含边界）的每个位置。
  如果 lights[i] = 0，则在位置 i 没有正常工作的灯泡。
如果一个位置被 至少 一个正常工作的灯泡照亮，则该位置是 可见的 。
你可以在 任意 位置安装 额外的 灯泡。每个安装在位置 j 的额外灯泡将照亮从 max(0, j - 1) 到 min(n - 1, j + 1)（包含边界）的位置。
返回使路上 每个 位置都可见所需安装的最少额外灯泡数量。
 */
class Solution3964 {
    public static void main(String[] args) {
        int[] lights = new int[]{0, 0, 0, 1, 0, 0, 0, 0};
        new Solution3964().minLights(lights);
    }

    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                // 照亮 [max(i-v,0),min(i+v,n-1)]
                diff[Math.max(i - v, 0)] += 1;
                diff[Math.min(i + v + 1, n)] -= 1;
            }
        }

        int ans = 0;
        int sumD = 0;
        for (int i = 0; i < n; i++) {
            sumD += diff[i];
            if (sumD == 0) {
                // 在 i+1 装一个灯泡,照亮 [i,i+2]
                ans += 1;
                sumD += 1;
                diff[Math.min(i + 3, n)] -= 1;
            }
        }
        return ans;
    }

    public int minLights1(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int radius = lights[i];
            if (radius == 0) {
                continue;
            }

            int left = Math.max(0, i - radius);
            int right = Math.min(n - 1, i + radius);
            diff[left]++;
            diff[right + 1]--;
        }

        int oldCoverage = 0;
        int extraRight = -1;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            oldCoverage += diff[i];

            if (oldCoverage == 0 && i > extraRight) {
                answer++;
                int position = Math.min(i + 1, n - 1);
                extraRight = Math.min(position + 1, n - 1);
            }
        }

        return answer;
    }
}

