package JAVA.Lecture_4_Loops.Questions;

import java.util.Scanner;

public class ForToCel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int S = sc.nextInt();
        int E = sc.nextInt();
        int w = sc.nextInt();

        for(int i=S; i<=E;i+=w){
            int cel = ((i-32)*5)/9;
            System.out.println(S +" "+ cel);
            S=S+w;
        }


        sc.close();
    }
}
