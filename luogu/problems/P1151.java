package luogu.problems;


import java.util.Scanner;

public class P1151 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt();

        boolean flag = false;
        for (int x = 10000; x <= 30000; x++) {
            int s1 = x / 100;
            int s2 = (x / 10) % 1000;
            int s3 = x % 1000;
            if (s1 % k == 0 && s2 % k == 0 && s3 % k == 0) {
                System.out.println(x);
                flag = true;
            }
        }
        if (!flag) {
            System.out.println("No");
        }

        sc.close();
    }

}
