package leetcode.problems.lcp;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/*
LCP 03. 机器人大冒险
力扣团队买了一个可编程机器人，机器人初始位置在原点(0, 0)。小伙伴事先给机器人输入一串指令command，机器人就会无限循环这条指令的步骤进行移动。指令有两种：
 U: 向y轴正方向移动一格
 R: 向x轴正方向移动一格。
不幸的是，在 xy 平面上还有一些障碍物，他们的坐标用obstacles表示。机器人一旦碰到障碍物就会被损毁。
给定终点坐标(x, y)，返回机器人能否完好地到达终点。如果能，返回true；否则返回false。
 */
class SolutionLCP003 {
    public static void main(String[] args) {
        new SolutionLCP003();
    }

    public boolean robot(String command, int[][] obstacles, int x, int y) {
        int xx = 0;
        int yy = 0;
        Set<Long> set = new HashSet<>();
        set.add(((long) xx << 30) | yy);
        for (int i = 0; i < command.length(); i++) {
            if (command.charAt(i) == 'U') {
                yy++;
            } else {
                xx++;
            }
            set.add(((long) xx << 30) | yy);
        }
        int cir = Math.min(x / xx, y / yy);
        if (set.contains(((long) (x - cir * xx) << 30) | (y - cir * yy)) == false) {
            return false;
        }
        for (int[] s : obstacles) {
            if (s.length != 2) continue;
            int x1 = s[0];
            int y1 = s[1];
            if (x1 > x || y1 > y) continue;
            cir = Math.min(x1 / xx, y1 / yy);
            if (set.contains(((long) (x1 - cir * xx) << 30) | (y1 - cir * yy)) == true) {
                return false;
            }
        }
        return true;
    }
}
