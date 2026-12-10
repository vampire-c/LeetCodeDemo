package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
830. 较大分组的位置
在一个由小写字母构成的字符串 s 中，包含由一些连续的相同字符所构成的分组。
例如，在字符串 s = "abbxxxxzyy" 中，就含有 "a", "bb", "xxxx", "z" 和 "yy" 这样的一些分组。
分组可以用区间 [start, end] 表示，其中 start 和 end 分别表示该分组的起始和终止位置的下标。上例中的 "xxxx" 分组用区间表示为 [3,6] 。
我们称所有包含大于或等于三个连续字符的分组为 较大分组 。
找到每一个 较大分组 的区间，按起始位置下标递增顺序排序后，返回结果。
 */
class Solution0830 {
    public static void main(String[] args) {
        // String s = "abbxxxxzzy";
        // String s = "abcdddeeeeaabbbcd";
        String s = "aaa";
        new Solution0830().largeGroupPositions(s);
    }

    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> ret = new ArrayList<>();
        int n = s.length();
        int num = 1;
        for (int i = 0; i < n; i++) {
            if (i == n - 1 || s.charAt(i) != s.charAt(i + 1)) {
                if (num >= 3) {
                    ret.add(Arrays.asList(i - num + 1, i));
                }
                num = 1;
            } else {
                num++;
            }
        }
        return ret;
    }

    public List<List<Integer>> largeGroupPositions1(String s) {
        List<List<Integer>> ans = new ArrayList<>();
        if (s.length() < 3) {
            return ans;
        }
        char[] chars = (s + "_").toCharArray();
        for (int left = 0, right = 1; right < chars.length; right++) {
            if (chars[left] != chars[right]) {
                if (right - left >= 3) {
                    ans.add(new ArrayList<>(List.of(left, right - 1)));
                }
                left = right;
            }
        }
        return ans;
    }
}
