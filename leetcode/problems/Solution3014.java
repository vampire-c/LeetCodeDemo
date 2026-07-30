package leetcode.problems;


class Solution3014 {
    public static void main(String[] args) {
        // new Solution3014().minimumPushes("abcde");
        new Solution3014().minimumPushes("xycdefghij");
    }

    public int minimumPushes(String word) {
        int n = word.length();
        int k = n / 8;
        int ans = 0;
        ans = (int) (8 * 0.5 * k * (k + 1) + (n % 8) * (k + 1));
        ans = 4 * k * (k + 1) + (n % 8) * (k + 1);
        ans = (4 * k + n % 8) * (k + 1);
        return ans;
    }

    public int minimumPushes1(String word) {
        int l = word.length();
        int x = l / 8;
        int ans = 0;
        int i = 1;
        while (i <= x) {
            ans += i * 8;
            i++;
        }
        ans += (l % 8) * i;
        return ans;
    }
}
