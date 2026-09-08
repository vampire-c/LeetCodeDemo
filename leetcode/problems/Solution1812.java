package leetcode.problems;

/*
给你一个坐标 coordinates ，它是一个字符串，表示国际象棋棋盘中一个格子的坐标。下图是国际象棋棋盘示意图。
如果所给格子的颜色是白色，请你返回 true，如果是黑色，请返回 false 。
给定坐标一定代表国际象棋棋盘上一个存在的格子。坐标第一个字符是字母，第二个字符是数字。
 */
class Solution1812 {
    public static void main(String[] args) {
        String coordinates = "a1";
        new Solution1812().squareIsWhite(coordinates);
    }

    public boolean squareIsWhite(String coordinates) {
        return coordinates.charAt(0) % 2 != coordinates.charAt(1) % 2;
    }

    public boolean squareIsWhite1(String coordinates) {
        if ("aceg".indexOf(coordinates.charAt(0)) == -1) {
            return "2468".indexOf(coordinates.charAt(1)) == -1;
        } else {
            return "1357".indexOf(coordinates.charAt(1)) == -1;
        }
    }
}
