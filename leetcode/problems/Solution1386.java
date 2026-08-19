package leetcode.problems;


import java.util.HashMap;
import java.util.Map;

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
