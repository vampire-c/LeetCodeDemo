package leetcode.problems;

/*
给你一个长度为 n 的字符串 moves ，该字符串仅由字符 'L'、'R' 和 '_' 组成。字符串表示你在一条原点为 0 的数轴上的若干次移动。
你的初始位置就在原点（0），第 i 次移动过程中，你可以根据对应字符选择移动方向：
如果 moves[i] = 'L' 或 moves[i] = '_' ，可以选择向左移动一个单位距离
如果 moves[i] = 'R' 或 moves[i] = '_' ，可以选择向右移动一个单位距离
返回在移动 n 次之后，可以到达的距离原点 最远 的点 到原点的距离。
 */
class Solution2833 {
    public static void main(String[] args) {
        // String s = "L_RL__R";
        String s = "_R__LL_";
        new Solution2833().furthestDistanceFromOrigin(s);
    }

    public int furthestDistanceFromOrigin(String moves) {
        int r = 0;
        int l = 0;
        for (char c : moves.toCharArray()) {
            if (c == 'R') {
                r++;
            } else if (c == 'L') {
                l++;
            }
        }
        return Math.abs(r - l) + moves.length() - r - l;
    }

    public int furthestDistanceFromOrigin1(String moves) {
        int ans = 0;
        int l = 0;
        for (int i = 0; i < moves.length(); i++) {
            char c = moves.charAt(i);
            if (c == 'R') {
                ans++;
            } else if (c == 'L') {
                ans--;
            } else {
                l++;
            }
        }
        return Math.abs(ans) + l;
    }
}
