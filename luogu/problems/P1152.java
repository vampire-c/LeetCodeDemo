package luogu.problems;


import java.util.Scanner;

public class P1152 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            boolean[] seen = new boolean[n];
            boolean jolly = true;
            int prev = sc.nextInt();

            for (int i = 1; i < n; i++) {
                int curr = sc.nextInt();
                int diff = Math.abs(curr - prev);

                if (diff < 1 || diff >= n || seen[diff]) {
                    jolly = false;
                } else {
                    seen[diff] = true;
                }

                prev = curr;
            }
            System.out.println(jolly ? "Jolly" : "Not Jolly");
        }

        sc.close();
    }

}
