package leetcode.problems;


class Solution3518 {
    public static void main(String[] args) {
        new Solution3518().smallestPalindrome("abba", 2);
    }

    public String smallestPalindrome(String s, int k) {
        int n = s.length();
        int m = n / 2;
        int[] total = new int[26];
        for (int i = 0; i < m; i++) {
            total[s.charAt(i) - 'a']++;
        }
        int[] cnt = new int[26];
        long perm = 1;
        int i = m - 1;
        int j = 25;
        for (; i >= 0 && perm < k; i--) {
            while (cnt[j] == total[j]) {
                j--;
            }
            cnt[j]++;
            perm = perm * (m - i) / cnt[j];
        }
        if (perm < k) {
            return "";
        }
        StringBuilder ans = new StringBuilder(n);
        for (int ch = 0; ch <= j; ch++) {
            ans.repeat('a' + ch, total[ch] - cnt[ch]);
        }
        int j0 = j;
        for (i++; i < m; i++) {
            for (j = j0; j < 26; j++) {
                if (cnt[j] == 0) {
                    continue;
                }
                long p = perm * cnt[j] / (m - i);
                if (p >= k) {
                    ans.append((char) ('a' + j));
                    cnt[j]--;
                    perm = p;
                    break;
                }
                k -= p;
            }
        }
        StringBuilder rev = new StringBuilder(ans).reverse();
        if (n % 2 > 0) {
            ans.append(s.charAt(n / 2));
        }
        ans.append(rev);
        return ans.toString();
    }

    public String smallestPalindrome1(String s, int k) {
        int n = s.length();
        int m = n / 2;
        int[] cnt = new int[26];
        for (int i = 0; i < m; i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        if (perm(m, cnt, k) < k) {
            return "";
        }
        char[] lefts = new char[m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < 26; j++) {
                if (cnt[j] == 0) {
                    continue;
                }
                cnt[j]--;
                int p = perm(m - i - 1, cnt, k);
                if (p >= k) {
                    lefts[i] = (char) (j + 'a');
                    break;
                }
                k -= p;
                cnt[j]++;
            }
        }
        StringBuilder ans = new StringBuilder(n);
        ans.append(lefts);
        if (n % 2 > 0) {
            ans.append(s.charAt(n / 2));
        }
        for (int i = m - 1; i >= 0; i--) {
            ans.append(lefts[i]);
        }
        return ans.toString();
    }

    private int perm(int sz, int[] cnt, int k) {
        long res = 1;
        for (int c : cnt) {
            if (c == 0) {
                continue;
            }
            res *= comb(sz, c, k);
            if (res >= k) {
                return k;
            }
            sz -= c;
        }

        return (int) res;
    }

    private int comb(int n, int m, int k) {
        m = Math.min(m, n - m);
        long res = 1;
        for (int i = 1; i <= m; i++) {
            res = res * (n + 1 - i) / i;
            if (res >= k) {
                return k;
            }
        }
        return (int) res;
    }


}
