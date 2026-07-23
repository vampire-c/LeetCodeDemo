package conjecture;

public class CollatzConjecture {

    public static void main(String[] args) {
        collatzConjecture();
    }

    /**
     * 考拉兹猜想：对于任意正整数i，如果i是偶数，则将i除以2；如果i是奇数，则将i乘以3再加1。重复这个过程，最终一定会得到1。
     */
    public static void collatzConjecture() {
        long i = 1;
        while (true) {
            if (check(i)) {
                System.out.println(i + ": V");
            } else {
                System.out.println(i + ": X");
            }
            i++;
        }
    }

    private static boolean check(long i) {
        if (i % 2 == 0) {
            i /= 2;
        } else {
            i *= 3;
            i += 1;
        }
        if (i == 1) {
            return true;
        } else {
            check(i);
        }
        return false;
    }
}
