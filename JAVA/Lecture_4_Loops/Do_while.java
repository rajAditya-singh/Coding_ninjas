package JAVA.Lecture_4_Loops;

import java.util.*;;

public class Do_while {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rn = new Random();
        int randomNo;
        
        int GuessedNo;
        int count = 0;
        do{
            System.out.print("Enter NO : ");
            GuessedNo=sc.nextInt();
            count++;
            randomNo = rn.nextInt(10);
            if(GuessedNo!=randomNo){
                System.out.println("Worng the no was " + randomNo);                
            }else{
                System.out.println("correct You took "+count+" Chances");
            }
        }while(GuessedNo!=randomNo);
        sc.close();
    }
}
