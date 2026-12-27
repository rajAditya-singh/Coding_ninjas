package JAVA.Lecture_4_Loops.Questions;

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int binary = sc.nextInt();
        int decimal = 0;
        int base = 1; // Represents 2^0 (1, 2, 4, 8, 16...)

        while (binary > 0) {
            int lastDigit = binary % 10;
            decimal = decimal + (lastDigit * base);
            
            binary = binary / 10;
            base = base * 2; // Move to the next power of 2
        }

        System.out.println(decimal); // Output: 21
        
        sc.close();
    }
    
}
