package leetcode.problems;

import java.util.*;

/*
2948. 交换得到字典序最小的数组
给你一个下标从 0 开始的 正整数 数组 nums 和一个 正整数 limit 。
在一次操作中，你可以选择任意两个下标 i 和 j，如果 满足 |nums[i] - nums[j]| <= limit ，则交换 nums[i] 和 nums[j] 。
返回执行任意次操作后能得到的 字典序最小的数组 。
如果在数组 a 和数组 b 第一个不同的位置上，数组 a 中的对应元素比数组 b 中的对应元素的字典序更小，则认为数组 a 就比数组 b 字典序更小。
例如，数组 [2,10,3] 比数组 [10,2,3] 字典序更小，下标 0 处是两个数组第一个不同的位置，且 2 < 10 。
 */
class Solution2948 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 5, 3, 9, 8};
        int limit = 2;
        new Solution2948().lexicographicallySmallestArray(nums, limit);
    }

    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;
        Integer[] pos = new Integer[n];
        Arrays.setAll(pos, i -> i); // 初始化pos[i]=i
        Arrays.sort(pos, Comparator.comparingInt(i -> nums[i]));
        // 排序后，nums[pos[i]]是递增
        List<Integer> groups = new ArrayList<>();
        int[] belong = new int[n];
        for (int i = 0; i < n; i++) {
            int p = pos[i];
            if (i == 0 || nums[p] - nums[pos[i - 1]] > limit) {
                groups.add(i); // 新的段，只需记录开始下标
            }
            // 记录pos[i]属于哪一段
            belong[p] = groups.size() - 1;
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int gid = belong[i];
            int curIdx = groups.get(gid);
            ans[i] = nums[pos[curIdx]];
            groups.set(gid, curIdx + 1);
        }
        return ans;
    }

    public int[] lexicographicallySmallestArray2(int[] nums, int limit) {
        int n = nums.length;
        Integer[] pos = new Integer[n];
        Arrays.setAll(pos, i -> i); // 初始化pos[i]=i
        Arrays.sort(pos, Comparator.comparingInt(i -> nums[i]));
        // 排序后，nums[pos[i]]是递增的
        List<ArrayDeque<Integer>> groups = new ArrayList<>();
        int[] belong = new int[n];
        for (int i = 0; i < n; i++) {
            int p = pos[i];
            if (i == 0 || nums[p] - nums[pos[i - 1]] > limit) {
                groups.add(new ArrayDeque<>()); // 新的段
            }
            // 保存同一段内的数据，同时记录pos[i]属于哪一段
            groups.getLast().add(nums[p]);
            belong[p] = groups.size() - 1;
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = groups.get(belong[i]).poll();
        }
        return ans;
    }

    public int[] lexicographicallySmallestArray1(int[] nums, int limit) {
        int n = nums.length;
        Integer[] pos = new Integer[n];
        Arrays.setAll(pos, i -> i); // 初始化pos[i]=i
        Arrays.sort(pos, Comparator.comparingInt(i -> nums[i]));
        // 排序后，nums[pos[i]]是递增的
        int[] ans = new int[n];
        int start = 0;
        for (int i = 0; i < n; i++) {
            if (i == n - 1 || nums[pos[i + 1]] - nums[pos[i]] > limit) { // 这一段的末尾
                // subPos是ans中的一组空位（不一定有序）
                // 我们需要把subPos对应的nums中的数从小到大地填入空位(从左到右填)
                // 为了能从左到右填，需要把subPos排序
                Integer[] subPos = Arrays.copyOfRange(pos, start, i + 1);
                Arrays.sort(subPos);
                for (int j = 0; j < subPos.length; j++) {
                    ans[subPos[j]] = nums[pos[start + j]];
                }
                start = i + 1;
            }
        }
        return ans;
    }
}
