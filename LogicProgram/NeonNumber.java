package LogicProgram;

import java.util.Scanner;

public class NeonNumber {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the value");
        int n = read.nextInt();
        int n1 = n*n;
        int rem = 0, sum =0;

        while (n1!=0) {
            rem = n1%10;
            sum+=rem;
            n1 = n1/10;
        }

        if (n==sum) {
            System.out.println(n +" is neon number");
        }else{
            System.out.println(n+ " is not a neon number");
        }

    }
}
