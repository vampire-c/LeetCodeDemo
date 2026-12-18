package leetcode.problems;

/*
4026. 工位的最大间隔
给你两个长度分别为 n 和 m 的字符串 skill 和 station。
skill[i] 表示工人 i 的技能，station[j] 表示工位 j 所支持的技能。
你必须将每一名工人分配到一个互不相同的工位。令 ji 表示分配给工人 i 的工位下标。有效的分配方案必须满足：
对于每个 0 <= i < n，都有 station[ji] == skill[i]。
按照工人的顺序，分配的工位下标必须严格递增，即 j0 < j1 < ... < jn - 1。
分配方案的间隔是分配给两名相邻工人的工位下标之间的最大差值。换句话说，它等于所有 1 <= i < n 中 ji - ji - 1 的最大值。
如果只有一名工人，则间隔为 0。
返回所有有效分配方案中可能得到的最大间隔。题目保证至少存在一种有效的分配方案。
 */
class Solution4026 {
    public static void main(String[] args) {
        String skill = "aa";
        String station = "aaaa";
        new Solution4026().maximumGap(skill, station);
    }

    public int maximumGap(String skill, String station) {
        char[] skillChars = skill.toCharArray();
        char[] stationChars = station.toCharArray();
        int n = skillChars.length;
        int[] suf = new int[n]; // skillChars[i,|skillChars|-1] 是 stationChars[suf[i],|stationChars|-1] 的子序列
        int j = stationChars.length - 1;
        for (int i = n - 1; i > 0; i--) {
            while (stationChars[j] != skillChars[i]) { // 题目保证 skillChars 是 stationChars 的子序列,下标不会越界
                j--;
            }
            suf[i] = j;
            j--;
        }

        int ans = 0;
        int pre = 0;
        for (int i = 0; i < n - 1; i++) {
            while (stationChars[pre] != skillChars[i]) {
                pre++;
            }
            // 此时 skillChars[0,i] 是 stationChars[0,pre] 的子序列
            // 此时 skillChars[i+1,|skillChars|-1] 是 stationChars[suf[i+1],|stationChars|-1] 的子序列
            ans = Math.max(ans, suf[i + 1] - pre);
            pre++;
        }
        return ans;
    }
}
