package leetcode.problems;

import java.util.*;

/*
4111. 统计一致子数组数目 I
给你一个整数数组 nums。
如果一个子数组中所有元素的 按位与 运算结果等于该子数组的 最小值 ，则称该子数组为 一致子数组 。
返回 nums 中 一致子数组 的个数。
子数组 是数组中一个连续、非空的元素序列。
 */
class Solution4111 {
    public static void main(String[] args) {
        int[] nums = new int[]{5, 3, 1, 2};
        new Solution4111().countConsistent(nums);
    }

    public int countConsistent(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        ArrayDeque<Integer> st = new ArrayDeque<>(); // 更快的写法见[java数组]
        st.push(-1); // 哨兵
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            while (st.size() > 1 && (nums[st.peek()] & x) == x) {
                st.pop();
            }
            left[i] = st.peek(); // nums[left[i]] 不是 x 的超集
            st.push(i);
        }

        st.clear();
        st.push(n);
        long ans = 0;
        for (int i = n - 1; i >= 0; i--) {
            int x = nums[i];
            while (st.size() > 1 && nums[st.peek()] != x && (nums[st.peek()] & x) == x) {
                st.pop();
            }
            int right = st.peek(); // nums[right] 不是 x 的超集
            st.push(i);
            ans += (long) (i - left[i]) * (right - i);
        }
        return (int) ans;
    }

    public int countConsistent2(int[] nums) {
        List<int[]> data = new ArrayList<>();
        List<Integer> st = new ArrayList<>();
        Map<Integer, Integer> pos = new HashMap<>();
        long ans = 0;

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];

            // x 入单调栈
            while (!st.isEmpty() && st.getLast() >= x) {
                pos.remove(st.getLast());
            }
            st.add(x);
            pos.put(x, i);

            // 计算右端点为 i 的子数组与值
            for (int[] p : data) {
                p[0] &= x;
            }
            // x 单独一个数作为子数组
            data.add(new int[]{x, i});

            // 原地去重(相同与值只保留最左边的)
            int m = 1;
            for (int j = 1; j < data.size(); j++) {
                if (data.get(j)[0] != data.get(j - 1)[0]) {
                    data.set(m++, data.get(j));
                }
            }
            data.subList(m, data.size()).clear();

            for (int k = 0; k < m; k++) {
                int andVal = data.get(k)[0];
                // 判断子数组最小值是否为 andVal
                Integer j = pos.get(andVal);
                if (j == null) {
                    continue;
                }

                int left = data.get(k)[1];
                int right = k < m - 1 ? data.get(k + 1)[1] - 1 : i;
                right = Math.min(right, j);
                ans += Math.max(right - left + 1, 0);
            }
        }
        return (int) ans;
    }

    public int countConsistent1(int[] nums) {
        List<int[]> data = new ArrayList<>();
        List<Integer> st = new ArrayList<>();
        long ans = 0;

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];

            // x 入单调栈
            while (!st.isEmpty() && nums[st.getLast()] >= x) {
                st.removeLast();
            }
            st.add(i);

            // 计算右端点为 i 的子数组与值
            for (int[] p : data) {
                p[0] &= x;
            }
            // x 单独一个数作为子数组
            data.add(new int[]{x, i});

            // 原地去重(相同与值只保留最左边的)
            int m = 1;
            for (int j = 1; j < data.size(); j++) {
                if (data.get(j)[0] != data.get(j - 1)[0]) {
                    data.set(m++, data.get(j));
                }
            }
            data.subList(m, data.size()).clear();

            for (int k = 0; k < m; k++) {
                int andVal = data.get(k)[0];
                // 判断子数组最小值是否为 andVal
                int j = lowerBound(st, nums, andVal);
                if (j == st.size() || nums[st.get(j)] != andVal) {
                    continue;
                }

                int left = data.get(k)[1];
                int right = k < m - 1 ? data.get(k + 1)[1] - 1 : i;
                right = Math.min(right, st.get(j));
                // 注：由于 nums[st[j-1]] < andVal，假如子数组包含 st[j-1]，那么与值会比 andVal 还小，矛盾
                // 所以子数组不可能包含 st[j-1]，所以无需考虑 st[j-1]
                ans += Math.max(right - left + 1, 0);
            }
        }
        return (int) ans;
    }

    private int lowerBound(List<Integer> st, int[] nums, int target) {
        int low = -1;
        int high = st.size();
        while (low + 1 < high) {
            int mid = (low + high) >>> 1;
            if (nums[st.get(mid)] >= target) {
                high = mid;
            } else {
                low = mid;
            }
        }
        return high;
    }
}
