package JAVA.Lecture_4_Loops.Questions;

import java.util.Scanner;

public class TermSOfAP {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int count = x;
        // for (int n = 1; count==0;n++){
        //     int series = 3*n+2;
        //     if(series%4!=0){
        //     System.out.print(" "+ series);
        //     count--;
        //     }
        // }

        int n=1;
        while(count!=0){
            int series = 3*n+2;
            if(series%4!=0){
            System.out.print(" "+ series);
            count--;
        }
        n++;
        }

        

        sc.close();
        
    }
    
}
