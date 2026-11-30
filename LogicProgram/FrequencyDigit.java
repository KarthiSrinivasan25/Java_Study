package LogicProgram;

import java.util.Scanner;

public class FrequencyDigit {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the value");
        int n = read.nextInt();
        System.out.println("Enter Digit");
        int digit = read.nextInt();
        int rem=0, count=0;
        while (n!=0) {
            rem = n%10;
            if (digit == rem) {
                count++;
            }
            n=n/10;
        }
        System.out.println("This "+digit+ " count is: " + count);
    }
}
