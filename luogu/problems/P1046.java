package luogu.problems;


import java.util.Scanner;

public class P1046 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] heights = new int[10];
        for (int i = 0; i < 10; i++) {
            int h = sc.nextInt();
            heights[i] = h;
        }
        int height = sc.nextInt();
        height += 30;
        int count = 0;
        for (int i : heights) {
            if (height >= i) {
                count++;
            }
        }
        System.out.println(count);

        sc.close();
    }

}
