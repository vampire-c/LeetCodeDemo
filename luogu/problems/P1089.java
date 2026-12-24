package luogu.problems;


import java.util.Scanner;

public class P1089 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int end = 0;

        for (int i = 1; i <= 12; i++) {
            sum += 300;
            int x = sc.nextInt();
            if (x > sum) {
                System.out.println(-i);
                return;
            }
            sum -= x;
            while (sum >= 100) {
                end += 100;
                sum -= 100;
            }
        }
        System.out.println((int) (end * 1.2 + sum));

        sc.close();
    }

}
