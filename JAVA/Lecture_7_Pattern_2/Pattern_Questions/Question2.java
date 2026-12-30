package JAVA.Lecture_7_Pattern_2.Pattern_Questions;

import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 0; i<=n; i++){
            for(int j = n-i; j<=i+1; j++){
                System.out.print((char)('A'+(i-1)));
            }
            System.out.println();
        }
        sc.close();
    }
}
