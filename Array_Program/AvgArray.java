package Array_Program;

import java.util.Scanner;

public class AvgArray {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        int size = read.nextInt();
        int value[] = new int[size];

        for(int i = 0; i<size; i++){
            value[i] = read.nextInt();
        }

        int sum = 0;
        float avg = 0;

        for(int j = 0; j<value.length; j++){
            sum = sum+ value[j];
        }

        //avg = sum/size;

        avg = (float) sum / size;

        System.out.println("Average: " + avg);
    }
}
