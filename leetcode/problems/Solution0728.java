package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
728. 自除数
自除数 是指可以被它包含的每一位数整除的数。
 例如，128 是一个 自除数 ，因为 128 % 1 == 0，128 % 2 == 0，128 % 8 == 0。
自除数 不允许包含 0 。
给定两个整数 left 和 right ，返回一个列表，列表的元素是范围 [left, right]（包括两个端点）内所有的 自除数 。
 */
class Solution0728 {
    public static void main(String[] args) {
        int left = 1;
        int right = 22;
        new Solution0728().selfDividingNumbers3(left, right);
    }

    static List<Integer> list = new ArrayList<>();
    static int[] hash = new int[10010];

    static {
        for (int i = 1; i <= 10000; i++) {
            int cur = i;
            boolean ok = true;
            while (cur != 0 && ok) {
                int u = cur % 10;
                if (u == 0 | i % u != 0) {
                    ok = false;
                }
                cur /= 10;
            }
            if (ok) {
                list.add(i);
            }
            hash[i] = list.size() - 1;
        }
    }

    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans = new ArrayList<>();
        int idx = list.get(hash[left]) == left ? hash[left] : hash[left] + 1;
        while (idx < list.size() && list.get(idx) <= right) {
            ans.add(list.get(idx++));
        }
        return ans;
    }

    static List<Integer> list3 = new ArrayList<>();

    static {
        out:for (int i = 1; i <= 10000; i++) {
            int cur = i;
            while (cur != 0) {
                int u = cur % 10;
                if (u == 0 || i % u != 0) {
                    continue out;
                }
                cur /= 10;
            }
            list3.add(i);
        }
    }

    public List<Integer> selfDividingNumbers3(int left, int right) {
        List<Integer> ans = new ArrayList<>();
        int l = 0;
        int r = list3.size() - 1;
        while (l < r) {
            int mid = l + r >> 1;
            if (list3.get(mid) >= left) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        while (r < list3.size() && list3.get(r) <= right) {
            ans.add(list3.get(r++));
        }
        return ans;
    }

    public List<Integer> selfDividingNumbers2(int left, int right) {
        List<Integer> ans = new ArrayList<>();
        out:for (int i = left; i <= right; i++) {
            int cur = i;
            while (cur != 0) {
                int tmp = cur % 10;
                if (tmp == 0 || i % tmp != 0) {
                    continue out;
                }
                cur /= 10;
            }
        }
        return ans;
    }

    public List<Integer> selfDividingNumbers1(int left, int right) {
        List<Integer> ans = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            if (check1(i)) {
                ans.add(i);
            }
        }
        return ans;
    }

    private boolean check1(int i) {
        int original = i;
        if (i < 10) {
            return true;
        }
        while (i > 0) {
            int digit = i % 10;
            if (digit == 0 || original % digit != 0) {
                return false;
            }
            i /= 10;
        }
        return true;
    }
}
