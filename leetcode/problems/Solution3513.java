package leetcode.problems;


class Solution3513 {
    public static void main(String[] args) {
        new Solution3513();
    }

    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        int ans;
        if (n <= 2) {
            ans = n;
        } else {
            ans = 1 << (32 - Integer.numberOfLeadingZeros(n));
        }
        return ans;
    }

    public int uniqueXorTriplets1(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        int ans = 1;
        while (ans <= n) {
            ans <<= 1;
        }
        return ans;
    }

}
