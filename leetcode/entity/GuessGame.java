package leetcode.entity;

public class GuessGame {

    /**
     * Forward declaration of guess API.
     *
     * @param num your guess
     * @return -1 if num is higher than the picked number
     * 1 if num is lower than the picked number
     * otherwise return 0
     * int guess(int num);
     */
    public static int guess(int num,int guess) {
        if (num > guess) {
            return -1;
        } else if (num < guess) {
            return 1;
        } else {
            return 0;
        }
    }
}
