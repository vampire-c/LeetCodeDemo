package leetcode.problems;

import java.util.Arrays;

/*
给你一个字符串 s 和一个 正 整数 k 。
从字符串 s 中选出一组满足下述条件且 不重叠 的子字符串：
每个子字符串的长度 至少 为 k 。
每个子字符串是一个 回文串 。
返回最优方案中能选择的子字符串的 最大 数目。
子字符串 是字符串中一个连续的字符序列。
 */
class Solution2472 {
    public static void main(String[] args) {
        String s = "abaccdbbd";
        int k = 3;
        new Solution2472().maxPalindromes(s, k);
    }

    public int maxPalindromes(String s, int k) {
        // Manacher 模板
        // 将 s 改造为 t，这样就不需要讨论 s.length() 的奇偶性，因为新串 t 的每个回文子串都是奇回文串（都有回文中心）
        // s 和 t 的下标转换关系：
        // (si+1)*2 = ti
        // ti/2-1 = si
        // ti 为偶数，对应奇回文串（从 2 开始）
        // ti 为奇数，对应偶回文串（从 3 开始）
        int n = s.length();
        char[] t = new char[n * 2 + 3];
        Arrays.fill(t, '#');
        t[0] = '^';
        for (int i = 0; i < n; i++) {
            t[i * 2 + 2] = s.charAt(i);
        }
        t[n * 2 + 2] = '$';
        // 定义一个奇回文串的回文半径=(长度+1)/2，即保留回文中心，去掉一侧后的剩余字符串的长度
        // halfLen[i] 表示在 t 上的以 t[i] 为回文中心的最长回文子串的回文半径
        // 即 [i-halfLen[i]+1, i+halfLen[i]-1] 是 t 上的一个回文子串
        int[] halfLen = new int[t.length - 2];
        halfLen[1] = 1;
        // boxR 表示当前右边界下标最大的回文子串的右边界下标+1
        // boxM 为该回文子串的中心位置
        // 二者的关系为 boxR = boxM + halfLen[boxM]
        int boxM = 0;
        int boxR = 0;
        for (int i = 2; i < halfLen.length; i++) {
            int hl = 1;
            if (i < boxR) {
                // 记 i 关于 boxM 的对称位置 i'=boxM*2-i
                // 若以 i' 为中心的最长回文子串范围超出了以 boxM 为中心的回文串的范围
                // 则 halfLen[i] 应先初始化为已知的回文半径 boxR-i，然后再继续暴力匹配
                // 否则 halfLen[i] 与 halfLen[i'] 相等
                hl = Math.min(boxR - i, halfLen[boxM * 2 - i]);
            }
            // 暴力扩展
            // 算法的复杂度取决于这部分执行的次数
            // 由于扩展之后 boxR 必然会更新（右移），且扩展的的次数就是 boxR 右移的次数
            // 因此算法的复杂度 = O(t.length) = O(n)
            while (t[i - hl] == t[i + hl]) {
                hl++;
                boxM = i;
                boxR = i + hl;
            }
            halfLen[i] = hl;
        }
        int ans = 0;
        for (int i = 0; i <= n - k; ) {
            if (isPalindrome(halfLen, i, i + k - 1)) {
                ans++;
                i += k;
                // 计算s[i+k,n-1]中的最优方案
            } else if (i < n - k && isPalindrome(halfLen, i, i + k)) {
                // 如果跳过不选，即使s[i+1,i+k]是回文串，剩余内容仍然是s[i+k+1,n-1]，并不会更优
                // 所以不需要考虑跳过s[i,i+k]的情况
                ans++;
                i += k + 1;
                // 计算s[i+k+1,n-1]中的最优方案
            } else {
                i++;
                // 计算s[i+1,n-1]中的最优方案
            }
        }
        return ans;
    }

    // 判断 s 的子串 [l,r] 是否为回文串
    private boolean isPalindrome(int[] halfLen, int l, int r) {
        // 根据下标转换关系得到子串 s[l,r] 在 t 中对应的回文中心下标为 l+r+2
        // t 中回文子串的长度为 hl*2-1
        // 由于其中 '#' 的数量总是比字母的数量多 1
        // 因此其在 s 中对应的回文子串的长度为 hl-1
        return halfLen[l + r + 2] > r - l + 1; // halfLen[l+r+2]-1 >= r-l+1
    }

    public int maxPalindromes2(String s, int k) {
        char[] ca = s.toCharArray();
        int n = s.length();
        int ans = 0;
        for (int i = 0; i <= n - k; ) {
            if (isPalindrome1(ca, i, i + k - 1)) {
                ans++;
                i += k;
                // 计算s[i+k,n-1]中的最优方案
            } else if (i < n - k && isPalindrome1(ca, i, i + k)) {
                // 如果跳过不选，即使s[i+1,i+k]是回文串，剩余内容仍然是s[i+k+1,n-1]，并不会更优
                // 所以不需要考虑跳过s[i,i+k]的情况
                ans++;
                i += k + 1;
                // 计算s[i+k+1,n-1]中的最优方案
            } else {
                i++;
                // 计算s[i+1,n-1]中的最优方案
            }
        }
        return ans;
    }

    public int maxPalindromes1(String s, int k) {
        char[] ca = s.toCharArray();
        int n = s.length();
        // f[i]表示从s[0,i-1]中选出的回文字串的最大数目
        int[] f = new int[n + 1];
        for (int i = k; i <= n; i++) {
            f[i] = f[i - 1]; // 不考虑s[i-1]
            if (isPalindrome1(ca, i - k, i - 1)) {
                f[i] = Math.max(f[i], f[i - k] + 1);
            }
            if (i > k && isPalindrome1(ca, i - k - 1, i - 1)) {
                f[i] = Math.max(f[i], f[i - k - 1] + 1);
            }
        }
        return f[n];
    }


    private boolean isPalindrome1(char[] s, int l, int r) {
        while (l < r) {
            if (s[l] != s[r]) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

}
