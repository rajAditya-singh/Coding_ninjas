package JAVA.Lecture_4_Loops;
import java.util.Scanner;
public class Prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int isprime=0;
        for(int i=2; i<n; i++){
            if(n%i==0){
                isprime=1;
                break;
            }
        };
        if(isprime==1){
            System.out.println("Is not a Prime no.");
        }else{
            System.out.println("Is a Prime No.");
        }

        sc.close();
    }
}
