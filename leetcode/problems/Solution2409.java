package leetcode.problems;

/*
2409. 统计共同度过的日子数
Alice 和 Bob 计划分别去罗马开会。
给你四个字符串 arriveAlice ，leaveAlice ，arriveBob 和 leaveBob 。
Alice 会在日期 arriveAlice 到 leaveAlice 之间在城市里（日期为闭区间），而 Bob 在日期 arriveBob 到 leaveBob 之间在城市里（日期为闭区间）。
每个字符串都包含 5 个字符，格式为 "MM-DD" ，对应着一个日期的月和日。
请你返回 Alice和 Bob 同时在罗马的天数。
你可以假设所有日期都在 同一个 自然年，而且 不是 闰年。每个月份的天数分别为：[31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31] 。
 */
class Solution2409 {
    public static void main(String[] args) {
        String arriveAlice = "08-15", leaveAlice = "08-18";
        String arriveBob = "08-16", leaveBob = "08-19";
        new Solution2409().countDaysTogether(arriveAlice, leaveAlice, arriveBob, leaveBob);
    }

    private static final int[] daysPreSum = new int[]{0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334, 365};

    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int left = calcDays(arriveAlice.compareTo(arriveBob) > 0 ? arriveAlice : arriveBob);
        int right = calcDays(leaveAlice.compareTo(leaveBob) < 0 ? leaveAlice : leaveBob);
        return Math.max(right - left + 1, 0);
    }

    private int calcDays(String s) {
        char[] chars = s.toCharArray();
        int month = (chars[0] - '0') * 10 + chars[1] - '0';
        int day = (chars[3] - '0') * 10 + chars[4] - '0';
        return daysPreSum[month - 1] + day;
    }

    private int[] days = new int[]{0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public int countDaysTogether1(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int arriveAliceInt = test(arriveAlice);
        int leaveAliceInt = test(leaveAlice);
        int arriveBobInt = test(arriveBob);
        int leaveBobInt = test(leaveBob);

        int startInt = Math.max(arriveAliceInt, arriveBobInt);
        int endInt = Math.min(leaveAliceInt, leaveBobInt);
        if (startInt > endInt) {
            return 0;
        }
        if (startInt / 100 == endInt / 100) {
            return endInt - startInt + 1;
        }
        int ans = days[startInt / 100] - startInt % 100;
        for (int i = startInt / 100 + 1; i < endInt / 100; i++) {
            ans += days[i];
        }
        ans += endInt % 100;
        return ans + 1;
    }

    private int test(String data) {
        return Integer.parseInt(data.substring(0, 2)) * 100 +
                Integer.parseInt(data.substring(3));
    }

}
