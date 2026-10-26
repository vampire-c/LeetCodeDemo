package leetcode.problems;


class Solution1344 {
    public static void main(String[] args) {
        int hour = 12, minutes = 30;
        new Solution1344().angleClock(hour, minutes);
    }

    public double angleClock(int hour, int minutes) {
        // double d = Math.abs((30 * (hour + minutes / 60)) - 6 * minutes);
        double d = Math.abs(30 * hour - 5.5 * minutes);
        return Math.min(d, 360 - d);
    }
}
