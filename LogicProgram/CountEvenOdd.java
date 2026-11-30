package LogicProgram;

import java.util.Scanner;

public class CountEvenOdd {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the value:");
        int n = read.nextInt();
        int even=0, odd=0;
        while (n!=0) {
            if (n%2==0) {
                even++;
               
            }else{
                odd++;
                
            }
            n=n/10;
        }
         System.out.println("Even Count: "+ even);
         
    }
}
