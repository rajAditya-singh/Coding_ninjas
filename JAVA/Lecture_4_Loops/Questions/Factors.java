package JAVA.Lecture_4_Loops.Questions;

import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count=0;
        for(int i = 2; i<n; i++){
            if(n%i==0){
                count++;
                System.out.print(i+" ");
            }
        }
        if(count==0){
            System.out.print(-1);
        }

        sc.close();
    }
}