package Array_Program;

import java.util.Scanner;

public class Descending {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int size = read.nextInt();

        int value[] = new int[size];

        for (int i = 0; i < size; i++) {
            value[i] = read.nextInt();
        }

        int temp = 0;

        for (int j = 0; j < value.length; j++) {

            for (int k = j+1; k < value.length; k++) {
             if (value[k]>value[j]) {
                   temp = value[j];
                value[j] = value[k];
                value[k] = temp;
             }
            }
        }

        for(int s = 0; s<value.length; s++){
            System.out.println(value[s]);
        }
    }
}

