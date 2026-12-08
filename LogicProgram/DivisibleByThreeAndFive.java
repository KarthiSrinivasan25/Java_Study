package LogicProgram;

import java.util.Scanner;

public class DivisibleByThreeAndFive {
    public static void main(String[] args) {

        Scanner read = new Scanner(System.in);

        System.out.println("Enter the start value");
        int start = read.nextInt();

        System.out.println("Enter the end value");
        int end = read.nextInt();

        System.out.println("Enter n1 value");
        int n1 = read.nextInt();

        System.out.println("Enter n2 value");
        int n2 = read.nextInt();

        for (int i = start; i <= end; i++) {

            if (i % n1 == 0 && i % n2 == 0) {
                System.out.println(i);
            }
        }
    }
}