package JAVA.Lecture_4_Loops;

import java.util.Scanner;

public class ForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // for(int i=1; i<=n; i++){
        //     System.out.println(i);
        // };

        //Sum Of Number

        for(int i = 1; i<=n; i++){
            int sum=0;
            sum=sum+i;
            System.out.println(sum);
        };

        sc.close();
    }
}
