package JAVA.Lecture_4_Loops.Questions;

import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x =sc.nextInt();
        int n =sc.nextInt();
        int power=x;
        while (n!=1) {
            power =power*x;
            n--;
        }
        System.out.println(power);
        sc.close();
    }
}
