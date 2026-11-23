package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
1352. 最后 K 个数的乘积
设计一个算法，该算法接受一个整数流并检索该流中最后 k 个整数的乘积。
实现 ProductOfNumbers 类：
  ProductOfNumbers() 用一个空的流初始化对象。
  void add(int num) 将数字 num 添加到当前数字列表的最后面。
  int getProduct(int k) 返回当前数字列表中，最后 k 个数字的乘积。你可以假设当前列表中始终 至少 包含 k 个数字。
题目数据保证：任何时候，任一连续数字序列的乘积都在 32 位整数范围内，不会溢出。
 */
class Solution1352 {
    public static void main(String[] args) {
        String[] strings = new String[]{"ProductOfNumbers", "add", "add", "add", "add", "add", "getProduct", "getProduct", "getProduct", "add", "getProduct"};
        int[] nums = new int[]{0, 3, 0, 2, 5, 4, 2, 3, 4, 8, 2};
        new Solution1352();
        ProductOfNumbers1 productOfNumbers = null;
        int index = 1;
        for (String string : strings) {
            if (string.equals("ProductOfNumbers")) {
                productOfNumbers = new ProductOfNumbers1();
            } else if (string.equals("add")) {
                productOfNumbers.add(nums[index++]);
            } else if (string.equals("getProduct")) {
                productOfNumbers.getProduct(nums[index++]);
            }
        }
    }


}

class ProductOfNumbers {

    private List<Integer> list = new ArrayList<>();

    public ProductOfNumbers() {
        list.add(1);
    }

    public void add(int num) {
        if (num != 0) {
            list.add(list.getLast() * num);
        } else {
            list.clear();
            list.add(1);
        }
    }

    public int getProduct(int k) {
        int size = list.size();
        if (size <= k) {
            return 0;
        }
        return list.getLast() / list.get(size - 1 - k);
    }
}

class ProductOfNumbers1 {

    private List<Integer> list;

    public ProductOfNumbers1() {
        list = new ArrayList<>();
    }

    public void add(int num) {
        list.add(num);
    }

    public int getProduct(int k) {
        int product = 1;
        int size = list.size() - 1;
        for (int i = 0; i < k; i++) {
            product *= list.get(size);
            size--;
        }
        return product;
    }
}