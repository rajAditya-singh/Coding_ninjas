package JAVA.Lecture_7_Pattern_2;

import java.util.Scanner;

public class CharacterPattern_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=0; i<n; i++){
            for(int j = i+1; j<=n+i; j++){
                System.out.print((char)('A'+j-1));
            }
            System.out.println();
        }

        sc.close();
    }
}
