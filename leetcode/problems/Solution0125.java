package leetcode.problems;

/*
如果在将所有大写字符转换为小写字符、并移除所有非字母数字字符之后，短语正着读和反着读都一样。则可以认为该短语是一个 回文串 。

字母和数字都属于字母数字字符。

给你一个字符串 s，如果它是 回文串 ，返回 true ；否则，返回 false 。
 */
class Solution0125 {

    static void main(String[] args) {
        new Solution0125().isPalindrome("A man, a plan, a canal: Panama");
    }

    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            char lc = s.charAt(left);
            char rc = s.charAt(right);
            if (!((lc >= '0' && lc <= '9') || (lc >= 'a' && lc <= 'z') || (lc >= 'A' && lc <= 'Z'))) {
                left++;
                continue;
            }
            if (!(((rc >= '0' && rc <= '9') || (rc >= 'a' && rc <= 'z') || (rc >= 'A' && rc <= 'Z')))) {
                right--;
                continue;
            }
            if (Character.toLowerCase(lc) != Character.toLowerCase(rc)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}