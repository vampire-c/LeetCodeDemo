package leetcode.problems;

/*
4080. 设计公交车座位预订系统
请你设计一个公交车座位预订系统。
公交车共有 n 排座位。每一排有四个座位，分别标记为 "A"、"B"、"C" 和 "D"。
座位 "A" 和 "D" 是 靠窗 座位；座位 "B" 和 "C" 是 中间 座位。在每一排中，座位 "A" 与座位 "B" 相邻，座位 "D" 与座位 "C" 相邻。
预订规则如下：
  预订一个 中间 座位（"B" 或 "C"）始终需要 1 秒。
  预订一个 靠窗 座位（"A" 或 "D"）时，如果与其 相邻的中间 座位 尚未 被预订，则需要 1 秒；如果相邻的中间座位 已经 被预订，则需要 3 秒（额外增加 2 秒延迟）。
一个座位由形如 "A1" 或 "D20" 的字符串表示，即一个从 A 到 D 的字母，后跟其所在的排号。
实现 BusBooking 类：
  BusBooking(int n)：使用 n 排空座位初始化系统。
  void toggle(string seat)：如果 seat 尚未被预订，则预订该座位；如果已经被预订，则释放该座位。
  int getTotalTime()：返回预订当前 所有 已预订座位所需的总时间（秒），预订顺序按照这些座位对应的 toggle 调用顺序。如果当前没有已预订座位，则返回 0。
  int getMinTime()：返回预订当前 所有 已预订座位所需的 最小 总时间（秒），可以任意调整这些座位的预订顺序。如果当前没有已预订座位，则返回 0。
注意：一个座位的时间开销会在其被预订时确定，取决于当时其他座位的预订状态。之后再预订或释放其他座位，都不会改变已经预订座位的时间开销。
 */
class Solution4080 {
    public static void main(String[] args) {
        BusBooking bb = new BusBooking(20);
        bb.toggle("B3");
        bb.toggle("A3");
        bb.getTotalTime();
        bb.getMinTime();
        bb.toggle("C3");
        bb.toggle("D3");
        bb.getTotalTime();
        bb.getMinTime();
    }


}

/**
 * Your BusBooking object will be instantiated and called as such:
 * BusBooking obj = new BusBooking(n);
 * obj.toggle(seat);
 * int param_2 = obj.getTotalTime();
 * int param_3 = obj.getMinTime();
 */
class BusBooking {

    private int[][] times;
    private int totalTime;
    private int minTime;

    public BusBooking(int n) {
        times = new int[n + 1][4];
    }

    public void toggle(String seat) {
        int row = Integer.parseInt(seat.substring(1));
        int[] rowTimes = times[row];
        int col = seat.charAt(0) - 'A';

        if (rowTimes[col] == 0) {
            int time;
            if ((col == 0 && rowTimes[1] > 0) || (col == 3 && rowTimes[2] > 0)) {
                time = 3;
            } else {
                time = 1;
            }
            totalTime += time;
            rowTimes[col] = time;
            minTime++;
        } else {
            totalTime -= rowTimes[col];
            rowTimes[col] = 0;
            minTime--;
        }
    }

    public int getTotalTime() {
        return totalTime;
    }

    public int getMinTime() {
        return minTime;
    }
}
