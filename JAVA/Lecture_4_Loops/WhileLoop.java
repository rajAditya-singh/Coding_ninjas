package JAVA.Lecture_4_Loops;

import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
        //Print 1 to n numbers using while loop
        // int i = 1;
        // while(i<=10){
        //     System.out.println(i);
        //     i++;
        // }

        //Take an input of a no. of 1 to n digit and print individual digit in opposite order

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        // int i  = 1;
        while (n!=0) {
            // if(n%10!=0){
            //     System.out.print(n%10);
            // }
            rev=rev*10+n%10;
            n=n/10;
        }
        System.out.println(rev);

        sc.close();
    }
}
