package leetcode.problems;

/*
2086. 喂食仓鼠的最小食物桶数
给你一个下标从 0 开始的字符串 hamsters ，其中 hamsters[i]  要么是：
 'H' 表示有一个仓鼠在下标 i ，或者
 '.' 表示下标 i 是空的。
你将要在空的位置上添加一定数量的食物桶来喂养仓鼠。如果仓鼠的左边或右边至少有一个食物桶，就可以喂食它。更正式地说，如果你在位置 i - 1 或者 i + 1 放置一个食物桶，就可以喂养位置为 i 处的仓鼠。
在 空的位置 放置食物桶以喂养所有仓鼠的前提下，请你返回需要的 最少 食物桶数。如果无解请返回 -1 。
 */
class Solution2086 {
    public static void main(String[] args) {
        String hamsters = "H..H";
        new Solution2086().minimumBuckets(hamsters);
    }

    public int minimumBuckets(String hamsters) {
        if (("H" + hamsters + "H").contains("HHH")) {
            return -1;
        }
        int H = hamsters.replace(".", "").length();
        int H_H = hamsters.split("H\\.H", -1).length - 1;
        return H - H_H;
    }

    public int minimumBuckets1(String hamsters) {
        char[] chars = hamsters.toCharArray();
        int ans = 0;
        int lastFood = -2;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '.') {
                continue;
            }
            if (lastFood == i - 1) {

            } else if (i < chars.length - 1 && chars[i + 1] == '.') {
                // 先考虑在右侧放食物
                lastFood = i + 1;
                ans++;
            } else if (i > 0 && chars[i - 1] == '.') {
                // 再考虑在左侧放食物
                // 无需记录lastFood 太远
                ans++;
            } else {
                return -1;
            }
        }
        return ans;
    }


}
