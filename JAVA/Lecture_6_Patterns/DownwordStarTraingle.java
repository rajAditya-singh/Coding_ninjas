package JAVA.Lecture_6_Patterns;

import java.util.Scanner;

public class DownwordStarTraingle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
        for(int i = 0; i<n; i++){
            for(int j = 0; j<i;j++){
                System.out.print(" ");
            }
            for(int k = 1; k<=(n-i); k++){
                System.out.print("*");
            }
            System.out.println();
        }


        // int space=1;
        // int z = n;
		// for(int i=1; i<=n; i++){
        //     for(int p=1;p<space; p++){
        //         System.out.print(" ");
        //     }
        //     space++;
        //     for(int j =1; j<=z; j++){
        //         System.out.print("*");
        //     }
        //     z--;
        //     System.out.println();
        // }
		sc.close();
    }
}
