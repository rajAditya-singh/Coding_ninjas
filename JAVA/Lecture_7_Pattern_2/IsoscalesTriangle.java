package JAVA.Lecture_7_Pattern_2;

import java.util.Scanner;

public class IsoscalesTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=n-i; j++){
                System.out.print(" ");
            }
            for (int k = 1; k<=i;k++){
                System.out.print(k);
            } 

            for(int x=i-1;x>0;x--){
                System.out.print(x);
            }
            System.out.println();
        }
    }
    
}
