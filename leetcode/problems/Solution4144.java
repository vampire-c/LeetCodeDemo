package leetcode.problems;

/*
4144. 子数组极值比之和 I
给你一个整数数组 nums。
对于一个 子数组，设：
  mx 为子数组的 最大值。
  mn 为子数组的 最小值。
子数组的 极值比 定义为 mx / mn，其中除法是 精确 执行的，不进行四舍五入。例如，3 / 2 = 1.5 且 7 / 4 = 1.75。
返回 nums 所有子数组的 极值比 之和。
与真实答案误差在 10-5 以内的答案将被接受。标准的 64 位浮点数类型（如 C++ 和 Java 中的 double，JavaScript 中的 Number，以及 Python 中的 float）具有足够的精度来满足此误差范围。
子数组 是数组中连续且非空的元素序列。
 */
class Solution4144 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 2};
        new Solution4144().extremumRatioSum(nums);
    }

    private int[] rMax, rMin, sumMax;
    private double[] sumMin, sumMaxMin;

    public double extremumRatioSum(int[] nums) {
        int m = (nums.length + 3) / 2;
        rMax = new int[m];
        rMin = new int[m];
        sumMax = new int[m];
        sumMin = new double[m];
        sumMaxMin = new double[m];
        return solve(nums, 0, nums.length - 1);
    }

    private double solve(int[] nums, int l, int r) {
        int x0 = nums[l];
        boolean allSame = true;
        for (int i = l + 1; i <= r; i++) {
            if (nums[i] != x0) {
                allSame = false;
                break;
            }
        }
        if (allSame) {
            long sz = r - l + 1;
            return sz * (sz + 1) / 2;
        }
        int mid = (l + r) >>> 1;
        double res = solve(nums, l, mid) + solve(nums, mid + 1, r);

        // 预处理右半的前缀最大值、前缀最小值、三个前缀和
        int size = r - mid;
        int max = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 1; i <= size; i++) {
            int num = nums[mid + i];
            max = Math.max(max, num);
            min = Math.min(min, num);
            rMax[i] = max;
            rMin[i] = min;
            sumMax[i] = sumMax[i - 1] + max;
            sumMin[i] = sumMin[i - 1] + 1.0 / min;
            sumMaxMin[i] = sumMaxMin[i - 1] + (double) max / min;
        }

        int p = 0;
        int q = 0;
        max = 0;
        min = Integer.MAX_VALUE;
        for (int i = mid; i >= l; i--) {
            max = Math.max(max, nums[i]);
            while (p < size && rMax[p + 1] <= max) {
                p++;
            }
            min = Math.min(min, nums[i]);
            while (q < size && rMin[q + 1] >= min) {
                q++;
            }
            // 最大值和最小值都来自左半
            res += (double) (Math.min(p, q) * max) / min;
            if (p < q) {
                // 最大值来自右半，最小值来自左半
                res += (double) (sumMax[q] - sumMax[p]) / min;
            } else if (q < p) {
                // 最大值来自左半，最小值来自右半
                res += max * (sumMin[p] - sumMin[q]);
            }
            // 最大值和最小值都来自右半
            res += sumMaxMin[size] - sumMaxMin[Math.max(p, q)];
        }
        return res;
    }

    public double extremumRatioSum1(int[] nums) {
        return solve1(nums, 0, nums.length - 1);
    }

    private double solve1(int[] nums, int l, int r) {
        if (l == r) {
            return 1;
        }
        int mid = (l + r) >>> 1;
        double res = solve1(nums, l, mid) + solve1(nums, mid + 1, r);

        // 预处理右半的前缀最大值、前缀最小值、三个前缀和
        int size = r - mid;
        int[] rMax = new int[size + 1];
        int[] rMin = new int[size + 1];
        int[] sumMax = new int[size + 1];
        double[] sumMin = new double[size + 1];
        double[] sumMaxMin = new double[size + 1];
        int max = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 1; i <= size; i++) {
            int num = nums[mid + i];
            max = Math.max(max, num);
            min = Math.min(min, num);
            rMax[i] = max;
            rMin[i] = min;
            sumMax[i] = sumMax[i - 1] + max;
            sumMin[i] = sumMin[i - 1] + 1.0 / min;
            sumMaxMin[i] = sumMaxMin[i - 1] + (double) max / min;
        }
        int p = 0;
        int q = 0;
        max = 0;
        min = Integer.MAX_VALUE;
        for (int i = mid; i >= l; i--) {
            max = Math.max(max, nums[i]);
            while (p < size && rMax[p + 1] <= max) {
                p++;
            }
            min = Math.min(min, nums[i]);
            while (q < size && rMin[q + 1] >= min) {
                q++;
            }

            // 最大值和最小值都来自左半
            res += (double) (Math.min(p, q) * max) / min;
            if (p < q) {
                // 最大值来自右半，最小值来自左半
                res += (double) (sumMax[q] - sumMax[p]) / min;
            } else if (q < p) {
                // 最大值来自左半，最小值来自右半
                res += max * (sumMin[p] - sumMin[q]);
            }
            // 最大值和最小值都来自右半
            res += sumMaxMin[size] - sumMaxMin[Math.max(p, q)];
        }
        return res;
    }


}
