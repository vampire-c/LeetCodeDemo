package conjecture;

public class GoldbachConjecture {
    public static void main(String[] args) {
        goldbachConjecture();
    }

    /**
     * 任一大于2的偶数，都可表示成两个素数之和。
     */
    public static void goldbachConjecture() {
        long l = 4;
        while (true) {
            long[] longs = check(l);
            System.out.println(l + " = " + longs[0] + " + " + longs[1]);
            l += 2;
        }
    }

    private static long[] check(long l) {
        for (long i = 2; i < l; i++) {
            if (isPrime(i) && isPrime(l - i)) {
                return new long[]{i, l - i};
            }
        }
        System.out.println("没有找到两个素数之和等于" + l);
        return new long[]{0, 0};
    }

    /**
     * 判断一个数是否是素数
     */
    public static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        long i = 3;
        while (i * i <= n) {
            if (n % i == 0) {
                return false;
            }
            i += 2;
        }
        return true;
    }


}
