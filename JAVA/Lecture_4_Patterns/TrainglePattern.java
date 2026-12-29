package JAVA.Lecture_4_Patterns;

import java.util.Scanner;

public class TrainglePattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int space=n;
        int no=1;
        for(int i = 1; i<=n; i++){
            for(int j=1; j<space; j++){
                System.out.print(" ");
            };
            for(int z=1; z<=no;z++){
                System.out.print(i);
            };
            System.out.println();
            space=space-1;
            no=no+2;
        };


        sc.close();
    }
}
