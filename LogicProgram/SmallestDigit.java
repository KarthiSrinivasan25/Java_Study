package LogicProgram;

import java.util.Scanner;

public class SmallestDigit {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the value:");
        int n = read.nextInt();
        int n1=n, rem;
        while (n!=0) {
            rem = n%10;
            if (rem<n1) {
                n1=rem;;
            }
            n = n/10;
        }

        System.out.println("Smallest Digit: "+ n1);
    }
}
