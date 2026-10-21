package leetcode.problems;

/*
3863. 将一个字符串排序的最小操作次数
给你一个由小写英文字母组成的字符串 s。
在一次操作中，你可以选择 s 的任意 子字符串（但 不能 是整个字符串），并将其按 非降序字母顺序 进行 排序。
返回使 s 按 非降序 排列所需的 最小 操作次数。如果无法做到，则返回 -1。
 */
class Solution3863 {
    public static void main(String[] args) {
        String s = "dog";
        new Solution3863().minOperations(s);
    }

    public int minOperations(String s) {
        char[] chars = s.toCharArray();
        int n = s.length();

        boolean isSorted = true;
        for (int i = 1; i < n; i++) {
            if (chars[i - 1] > chars[i]) {
                isSorted = false;
                break;
            }
        }
        // chars 已经是升序
        if (isSorted) {
            return 0;
        }

        // 长为 2 , 无法排序
        if (n == 2) {
            return -1;
        }

        char mn = chars[0];
        char mx = chars[0];
        for (char ch : chars) {
            mn = (char) Math.min(mn, ch);
            mx = (char) Math.max(mx, ch);
        }

        // 如果 chars[0] 是最小值, 排序 [1,n-1] 即可
        // 如果 chars[n-1] 是最大值, 排序 [0,n-2] 即可
        if (chars[0] == mn || chars[n - 1] == mx) {
            return 1;
        }

        // 如果 [1,n-2] 中有最小值, 那么先排序 [0,n-2], 把最小值排在最前面, 然后排序 [1,n-1] 即可
        // 如果 [1,n-2] 中有最大值, 那么先排序 [1,n-1], 把最大值排在最后面, 然后排序 [0,n-2] 即可
        for (int i = 1; i < n - 1; i++) {
            if (chars[i] == mn || chars[i] == mx) {
                return 2;
            }
        }

        // 现在只剩下一种情况: chars[0] 是最大值, chars[n-1] 是最小值, 且 [1,n-2] 不含最小值和最大值
        // 先排序 [0,n-2], 把最大值排到 n-2
        // 然后排序 [1,n-1], 把最大值排在最后面, 且最小值排在 1
        // 最后排序 [0,n-2], 把最小值排在最前面
        return 3;
    }
}
