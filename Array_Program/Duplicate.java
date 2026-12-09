
package Array_Program;

import java.util.Scanner;

public class Duplicate {
    public static void main(String[] args) {

        Scanner read = new Scanner(System.in);

        System.out.println("Enter the size of an array");
        int size = read.nextInt();

        int value[] = new int[size];

        System.out.println("Enter array values");

        for (int i = 0; i < size; i++) {
            value[i] = read.nextInt();
        }

        for (int j = 0; j < value.length; j++) {

            int count = 1;
            boolean alreadyChecked = false;

            // Check previous elements
            for (int p = 0; p < j; p++) {

                if (value[j] == value[p]) {
                    alreadyChecked = true;
                    break;
                }
            }

            // If not checked already
            if (!alreadyChecked) {

                // Check next elements
                for (int k = j + 1; k < value.length; k++) {

                    if (value[j] == value[k]) {
                        count++;
                    }
                }

                if (count > 1) {
                    System.out.println("Duplicate Element is: " + value[j]);
                }
            }
        }

        read.close();
    }
}
