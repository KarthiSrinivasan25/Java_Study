package Array_Program;

import java.util.Scanner;

public class Frequency {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        System.out.println("Enter the size of an array");
        int size = read.nextInt();

        int value[] = new int[size];

        System.out.println("Enter array values");

        for (int i = 0; i < size; i++) {
            value[i] = read.nextInt();
        }

        System.out.println("Element\u0020Frequency");
        for (int j = 0; j < value.length; j++) {
            int count = 0;

            boolean alreadyChecked = false;

            // Check previous elements
            for (int p = 0; p < j; p++) {

                if (value[j] == value[p]) {
                    alreadyChecked = true;
                    break;
                }
            }

            if (alreadyChecked == false) {
                for (int k = 0; k < value.length; k++) {
                    if (value[j] == value[k]) {
                        count++;
                    }
                }

                System.out.println(value[j] + "\u0020" + count);

            }

        }
    }
}
