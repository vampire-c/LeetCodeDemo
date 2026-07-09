package leetcode.problems;

/*
给定一个长度为 n 的整数 山脉 数组 arr ，其中的值递增到一个 峰值元素 然后递减。

返回峰值元素的下标。

你必须设计并实现时间复杂度为 O(log(n)) 的解决方案。
 */
class Solution0852 {
    public static void main(String[] args) {
        new Solution0852().peakIndexInMountainArray1(new int[]{0, 5, 7, 9, 10, 5, 2});
    }

    public int peakIndexInMountainArray1(int[] arr) {
        int left = 0;
        int right = arr.length - 2;
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[mid + 1]) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }

    public int peakIndexInMountainArray(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return i - 1;
            }
        }
        return arr.length - 1;
    }

}
