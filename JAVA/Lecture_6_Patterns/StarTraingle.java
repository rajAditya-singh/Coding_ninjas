package JAVA.Lecture_6_Patterns;

import java.util.Scanner;

public class StarTraingle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            int p = n;
            for (int j = 1; j <= i; j++) {
                System.out.print(p);
                p = p - 1;
            }
            System.out.println();
        }

        // int N = 5;
        // int start = 1;
        // for (int i = 0; i <= N; i++) {
        // if (i % 2 == 0)
        // start = 1;
        // else
        // start = 0;
        // for (int j = 0; j <= i; j++) {
        // System.out.print(start);
        // start = 1 - start;
        // }
        // System.out.println();
        // }
    }
}
