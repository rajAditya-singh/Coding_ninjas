package JAVA.Lecture_6_Patterns;

import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {
        // Build Square Star
        Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		for (int i = 1; i <= N; i++) {
            for (int j = N; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
        
    }
}
