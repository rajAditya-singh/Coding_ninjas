package JAVA.Lecture_7_Pattern_2.Pattern_Questions;

import java.util.Scanner;

public class TriangleofNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1;j<=n-i; j++){
                System.out.print(" ");
            }
            for(int k =0; k<i; k++){
                System.out.print(i+k);
            }

            for(int x=2*(i-1); x>=i; x--){
                System.out.print(x);
            }
            System.out.println();
        }



        sc.close();
    }
}
