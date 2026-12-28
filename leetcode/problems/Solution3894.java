package leetcode.problems;

/*
3894. 交通信号灯的颜色
 */
class Solution3894 {
    public static void main(String[] args) {
        int timer = 60;
        new Solution3894().trafficSignal(timer);
    }

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }
        if (timer == 30) {
            return "Orange";
        }
        if (30 < timer && timer <= 90) {
            return "Red";
        }
        return "Invalid";

    }
}
