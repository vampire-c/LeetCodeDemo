package leetcode.problems;


import java.util.HashMap;
import java.util.Map;

/*
如上图所示，电影院的观影厅中有 n 行座位，行编号从 1 到 n ，且每一行内总共有 10 个座位，列编号从 1 到 10 。
给定一个二维数组 reservedSeats ，其中 reservedSeats[i] = [rowi, seati] 表示第 rowi 行的座位 seati 已经被预定。
四人小组必须被安排在同一排的四个座位上。该小组可以坐在以下座位块之一：
座位 2, 3, 4, 5
座位 4, 5, 6, 7
座位 6, 7, 8, 9
只有当该块中的所有座位都 没有 被预订时，才能使用该块。每个座位 最多 只能分配给一个小组。
返回一个整数，表示可以分配的 最大 四人小组数量。
 */
class Solution1386 {
    public static void main(String[] args) {
        int[][] reservedSeats = new int[][]{{1, 2}, {1, 3}, {1, 8}, {2, 6}, {3, 1}, {3, 10}};
        new Solution1386().maxNumberOfFamilies(3, reservedSeats);
    }

    public int maxNumberOfFamilies1(int n, int[][] reservedSeats) {
        int left = 0b11110000;
        int middle = 0b11000011;
        int right = 0b00001111;
        Map<Integer, Integer> occupied = new HashMap<>();
        for (int[] seat : reservedSeats) {
            if (seat[1] >= 2 && seat[1] <= 9) {
                int origin = occupied.containsKey(seat[0]) ? occupied.get(seat[0]) : 0;
                int value = origin | (1 << (seat[1] - 2));
                occupied.put(seat[0], value);
            }
        }
        int ans = (n - occupied.size()) * 2;
        for (Map.Entry<Integer, Integer> entry : occupied.entrySet()) {
            int row = entry.getKey();
            int bitmask = entry.getValue();
            if (((bitmask | left) == left) || ((bitmask | middle) == middle) || ((bitmask | right) == right)) {
                ans++;
            }
        }
        return ans;
    }

    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, Integer> seats = new HashMap<>();// 2-9有预定座位的行->这一行具体哪些座位被预定
        for (int[] r : reservedSeats) {
            int seat = r[1];
            if (2 <= seat && seat <= 9) {
                seats.merge(r[0], 1 << (seat - 2), (a, b) -> a | b);
            }
        }
        // 如果某一行只有1和10被预定，那么这一行不会插到哈希表中（相当于这一行是空的）
        int emptyRows = n - seats.size();
        int ans = emptyRows * 2;// 一个空行可以容量2个四人小组
        for (Integer value : seats.values()) {
            // 在哈希表中的行，由于2-9至少一个座位被预定，所以至多容纳1个四人小组，ans至多增加1
            if ((value & 0b1111) == 0 || (value & 0b111100) == 0 || (value & 0b11110000) == 0) {
                ans++;
            }
        }
        return ans;
    }
}
