package JAVA.Lecture_4_Loops.Questions;

import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x =sc.nextInt();
        int n =sc.nextInt();
        int power=1;
        while (n!=0) {
            power =power*x;
            n--;
        }
        System.out.println(power);
        // if(n!=0){

        //     for(int i=1; i<n; i++){
        //         power=power*x;
        //     }
        //     System.out.println(power);
        // }else{
        //     System.out.println(1);
        // }

        sc.close();
    }
}
