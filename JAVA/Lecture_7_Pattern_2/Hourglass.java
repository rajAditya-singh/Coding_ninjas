package JAVA.Lecture_7_Pattern_2;

import java.util.Scanner;

public class Hourglass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int space=1; space<i;space++){
                System.out.print(" ");
            }

            for(int j=i+1-1; j<=n; j++){
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.println();
        }

        for(int x=1; x<n;x++){
            for(int space2=1; space2<=n-x-1;space2++){
                System.out.print(" ");
            }
            for(int y=n+x-2;y<=n; y++){
                System.out.print(y);
                System.out.print(" ");
            }
            System.out.println();

        }
        sc.close();
    }
}
