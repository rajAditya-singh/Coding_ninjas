package JAVA.Lecture_4_Loops;
import java.util.*;
public class First4Prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int count=0;
        // for(int i = 2; i<=20;){
        //     count=count+1;
        //     if(count<=4){
        //         System.out.println(i);
        //     }else{
        //         break;
        //     }
        //     i=i+2;
        // }

        for(int i = 1; i<=50;i++){
            if (i%2==0) {
                count=count+1;
                if(count<=n){
                    System.out.println(i);
                }else{
                    break;
                }
            }
        }
    }
}
