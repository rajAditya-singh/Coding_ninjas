package JAVA.Lecture_4_Loops;

import java.util.Scanner;

public class NestedLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i =2; i<n; i++){
            boolean isPrime = true;
            // if(n%i==0){
            //     isPrime=false;
                
            // }
            for(int j=2; j<i; j++){
                if(i%j==0){
                    isPrime=false;
                    break;
                }
            }
            if(isPrime){
                System.out.print(i+ " ");
            }

        }
        
        sc.close();
    }
}
