package leetcode.problems;

/*
704. 二分查找
给定一个 n 个元素有序的（升序）整型数组 nums 和一个目标值 target ，写一个函数搜索 nums 中的 target，
如果 target 存在返回下标，否则返回 -1。
你必须编写一个具有 O(log n) 时间复杂度的算法。
 */
class Solution0704 {
    public static void main(String[] args) {
        int[] nums = new int[]{-1, 0, 3, 5, 9, 12};
        int target = 2;
        new Solution0704().search(nums, target);
    }

    public int search(int[] nums, int target) {
        int i = lowerBound(nums, target);
        return nums[i] == target ? i : -1;
    }

    // 闭区间写法
    private int lowerBound(int[] nums, int target) {
        int left = 0, right = nums.length - 2;
        // 闭区间 [left,right]
        while (left <= right) {
            // 循环不变量
            // nums[left-1] < target
            // nums[right+1] >= target
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                // 范围缩小到 [mid+1,right]
                left = mid + 1;
            } else {
                // 范围缩小到 [left,mid-1]
                right = mid - 1;
            }
        }
        // 或者 right+1
        return left;
    }

    // 左闭右开区间写法
    private int lowerBound2(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        // 左闭右开区间 [left,right)
        while (left < right) {
            // 循环不变量
            // nums[left-1] < target
            // nums[right] >= target
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                // 范围缩小到 [mid+1,right)
                left = mid + 1;
            } else {
                // 范围缩小到 [left,mid)
                right = mid;
            }
        }
        // 或者 right
        return left;
    }


    // 开区间写法
    private int lowerBound3(int[] nums, int target) {
        int left = -1, right = nums.length - 1;
        while (left +1 < right) {
            // 循环不变量
            // nums[left] < target
            // nums[right] >= target
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                // 范围缩小到 (mid,right)
                left = mid;
            } else {
                // 范围缩小到 (left,mid)
                right = mid;
            }
        }
        // 或者 left+1
        return right;
    }


    public int searchA(int[] nums, int target) {
        int i = lowerBoundA(nums, target);
        return i < nums.length && nums[i] == target ? i : -1;
    }


    // lowerBound 返回最小的满足 nums[i] >= target 的 i
    // 如果数组为空, 或者所有数都 < target, 则返回 nums.length
    // 要求 nums 是非递减的, 即 nums[i] <= nums[i+1]

    // 闭区间写法
    private int lowerBoundA(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        // 闭区间[left,right]
        while (left <= right) {
            // 循环不变量
            // nums[left-1] < target
            // nums[right+1] >= target
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                // 范围缩小到 [mid+1,right]
                left = mid + 1;
            } else {
                // 范围缩小到 [left,mid-1]
                right = mid - 1;
            }
        }
        // 或者 right+1
        return left;
    }

    // 左闭右开区间写法
    private int lowerBoundA2(int[] nums, int target) {
        int left = 0, right = nums.length;
        // 左闭右开区间 [left,right)
        while (left < right) {
            // 循环不变量
            // nums[left-1] < target
            // nums[right] >= target
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                // 范围缩小到 [mid+1,right)
                left = mid + 1;
            } else {
                // 范围缩小到 [left,mid)
                right = mid;
            }
        }
        // 或者 right
        return left;
    }

    // 开区间写法
    private int lowerBoundA3(int[] nums, int target) {
        int left = -1, right = nums.length;
        // 开区间 (left,right)
        while (left + 1 < right) {
            // 循环不变量
            // nums[left] < target
            // nums[right] >= target
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                // 范围缩小到 (mid,right)
                left = mid;
            } else {
                // 范围缩小到 (left,mid)
                right = mid;
            }
        }
        // 或者 left+1
        return right;
    }

}
