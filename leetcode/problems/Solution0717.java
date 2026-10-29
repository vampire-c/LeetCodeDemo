package leetcode.problems;

/*
717. 1 比特与 2 比特字符
有两种特殊字符：
 第一种字符可以用一比特 0 表示
 第二种字符可以用两比特（10 或 11）表示
给你一个以 0 结尾的二进制数组 bits ，如果最后一个字符必须是一个一比特字符，则返回 true 。
 */
class Solution0717 {
    public static void main(String[] args) {
        int[] bits = new int[]{1, 0, 0};
        new Solution0717().isOneBitCharacter(bits);
    }

    public boolean isOneBitCharacter(int[] bits) {
        int n = bits.length;
        int i = n - 2;
        while (i >= 0 && bits[i] == 1) {
            i--;
        }
        return (n - i) % 2 == 0;
    }

    public boolean isOneBitCharacter1(int[] bits) {
        int n = bits.length;
        int i = 0;
        while (i < n - 1) {
            i += bits[i] + 1;
        }
        return i == n - 1;
    }
}
