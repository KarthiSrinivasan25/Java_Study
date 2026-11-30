package LogicProgram;
import java.util.*;
public class SumOddEven {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the value");
        int n = read.nextInt();
        int rem = 0, even =0, odd=0;
        
        while (n!=0) {
            rem = n%10;
            if (rem%2==0) {
                even+=rem;
            }else{
                 odd+=rem;
            }
            n = n/10;
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}
