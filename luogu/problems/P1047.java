package luogu.problems;


import java.util.Scanner;

public class P1047 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int m = sc.nextInt();
        boolean[] removed = new boolean[length + 1];
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            for (int j = u; j <= v; j++) {
                removed[j] = true;
            }
        }
        int remaining = 0;
        for (boolean b : removed) {
            if (!b) {
                remaining++;
            }
        }

        System.out.println(remaining);

        sc.close();
    }

}
