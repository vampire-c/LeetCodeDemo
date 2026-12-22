package luogu.problems;


import java.util.Scanner;

public class P1035 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        double sum = 0.0;
        int n = 0;
        while (sum <= k) {
            n++;
            sum += 1D / n;
        }
        System.out.println(n);

        sc.close();
    }

}
