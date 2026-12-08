package Array_Program;

import java.util.Scanner;

public class SumArray {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        int size = read.nextInt();

        int value[] = new int[size];

        for(int i = 0; i<size; i++){
            value[i] = read.nextInt();
        }

        int sum =0;

        for(int j =0; j<value.length; j++){
            sum = sum + value[j];
        }

        System.out.println("Sum: " + sum);
    }
}
