package JAVA.Lecture_7_Pattern_2;

import java.util.Scanner;

public class InvertedTriangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();

        for(int i = 0; i<n; i++){
            for(int j = 1; j<=n-i;j++){
                System.out.print(n-i);
            }
            System.out.println();
        }
    }
}
