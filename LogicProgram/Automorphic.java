package LogicProgram;

import java.util.Scanner;

public class Automorphic {
    public static void main(String[] args) {

        Scanner read = new Scanner(System.in);

        System.out.println("Enter the value");
        int n = read.nextInt();

        int original = n;
        int n1 = n * n;

        int rem = 0, temp = 0;
        int count = 0, count1 = 0;

        int t = n;

        while (t != 0) {
            count++;
            t = t / 10;
        }

        if (n == 0) {
            count = 1;
        }

        while (count1 < count) {
            rem = n1 % 10;
            temp = rem * (int)Math.pow(10, count1) + temp;

            count1++;
            n1 = n1 / 10;
        }

        if (original == temp) {
            System.out.println(original + " is an Automorphic Number");
        } else {
            System.out.println(original + " is not an Automorphic Number");
        }

         System.out.println(temp);
    }
}