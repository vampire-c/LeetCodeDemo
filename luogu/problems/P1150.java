package luogu.problems;


import java.util.Scanner;

public class P1150 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int total = n;
        int butts = n;

        while (butts >= k) {
            int exchanged = butts / k;
            int leftover = butts % k;

            total += exchanged;
            butts = leftover + exchanged;
        }

        System.out.println(total);

        sc.close();
    }

}
