package luogu.problems;


import java.util.Scanner;

public class P1085 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ans = 0;
        int max = 8;
        int t = 0;
        for (int i = 1; i <= 7; i++) {
            t += sc.nextInt();
            t += sc.nextInt();
            if (t > max) {
                max = t;
                ans = i;
            }
            t = 0;
        }

        System.out.println(ans);

        sc.close();
    }

}
