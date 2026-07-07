package leetcode.problems;

import java.util.Arrays;

/*
给定由 n 个字符串组成的数组 strs，其中每个字符串长度相等。

选取一个删除索引序列，对于 strs 中的每个字符串，删除对应每个索引处的字符。

比如，有 strs = ["abcdef", "uvwxyz"]，删除索引序列 {0, 2, 3}，删除后 strs 为["bef", "vyz"]。

假设，我们选择了一组删除索引 answer，那么在执行删除操作之后，最终得到的数组的元素是按 字典序（strs[0] <= strs[1] <= strs[2] ... <= strs[n - 1]）排列的，然后请你返回 answer.length 的最小可能值。
 */
class Solution0955 {

    public static void main(String[] args) {
        new Solution0955().minDeletionSize2(new String[]{"cba", "daf", "ghi"});
    }

    public int minDeletionSize2(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();
        int size = n - 1;
        int[] checkList = new int[size];
        for (int i = 0; i < size; i++) {
            checkList[i] = i;
        }
        int ans = 0;
        next:
        for (int j = 0; j < m; j++) {
            for (int t = 0; t < size; t++) {
                int i = checkList[t];
                if (strs[i].charAt(j) > strs[i + 1].charAt(j)) {
                    ans++;
                    continue next;
                }
            }
            int newSize = 0;
            for (int t = 0; t < size; t++) {
                int i = checkList[t];
                if (strs[i].charAt(j) == strs[i + 1].charAt(j)) {
                    checkList[newSize++] = i;
                }
            }
            size = newSize;
        }
        return ans;
    }

    public int minDeletionSize1(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();
        String[] a = new String[n];
        Arrays.fill(a, "");

        int ans = 0;
        next:
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n - 1; i++) {
                if ((a[i] + strs[i].charAt(j)).compareTo
                        (a[i + 1] + strs[i + 1].charAt(j)) > 0) {
                    ans++;
                    continue next;
                }
            }

            for (int i = 0; i < n; i++) {
                a[i] += strs[i].charAt(j);
            }
        }
        return ans;
    }

    public int minDeletionSize(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();

        boolean[] flag = new boolean[n];
        int ans = 0;

        for (int i = 0; i < m; i++) {
            boolean keep = true;
            for (int j = 0; j < n - 1; j++) {
                if (!flag[j]) {
                    if (strs[j].charAt(i) > strs[j + 1].charAt(i)) {
                        keep = false;
                        break;
                    }

                }
            }

            if (!keep) {
                ans++;
                continue;
            }

            for (int j = 0; j < n - 1; j++) {
                if (strs[j].charAt(i) < strs[j + 1].charAt(i)) {
                    flag[j] = true;
                }

            }

        }

        return ans;
    }
}