package leetcode.problems;

/*
4024. 最近的可用无人机
给你一个二维整数数组 drones，其中 drones[i] = [xi, yi, rangei] 表示第 ith 架无人机的横坐标、纵坐标和飞行范围。
另给你一个整数数组 target = [tx, ty]，表示目标的坐标。
如果无人机 drones[i] 的坐标与目标坐标之间的曼哈顿距离小于或等于其 rangei，则该无人机能够到达目标。
返回能够到达目标且与目标之间曼哈顿距离最小的无人机的下标。如果存在多个符合条件的无人机，则返回其中最小的下标。如果没有无人机能够到达目标，则返回 -1。
两个坐标 (xi, yi) 和 (xj, yj) 之间的曼哈顿距离为 |xi - xj| + |yi - yj|。
 */
class Solution4024 {
    public static void main(String[] args) {
        int[][] drones = new int[][]{{0, 0, 8}, {2, 2, 9}};
        int[] target = new int[]{3, 4};
        new Solution4024().nearestDrone(drones, target);
    }

    public int nearestDrone(int[][] drones, int[] target) {
        int minDistance = Integer.MAX_VALUE;
        int ans = -1;
        for (int i = 0; i < drones.length; i++) {
            int distance = Math.abs(drones[i][0] - target[0]) + Math.abs(drones[i][1] - target[1]);
            if (distance < minDistance && distance <= drones[i][2]) {
                minDistance = distance;
                ans = i;
            }
        }
        return ans;
    }

    public int nearestDrone1(int[][] drones, int[] target) {
        int ans = -1;
        int minDistance = Integer.MAX_VALUE;
        for (int i = 0; i < drones.length; i++) {
            int distance = Math.abs(drones[i][0] - target[0]) + Math.abs(drones[i][1] - target[1]);
            if (distance <= drones[i][2]) {
                if (ans == -1) {
                    ans = i;
                    minDistance = distance;
                } else if (distance < minDistance) {
                    ans = i;
                    minDistance = distance;
                } else if (distance == minDistance) {
                    ans = Math.min(ans, i);
                }
            }
        }
        return ans;
    }
}
