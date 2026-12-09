package Array_Program;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
         Scanner read = new Scanner(System.in);
         System.out.println("Ente the size of an array");
        int size = read.nextInt();

        int value[] = new int[size];
        System.out.println("Enter an array values");
        for (int i = 0; i < size; i++) {
            value[i] = read.nextInt();
        }

        System.out.println("Enter Searching Element");
        int n = read.nextInt();

        boolean found = false;

        for(int j = 0; j<value.length; j++){
            if (value[j]==n) {
                System.out.println("Element Found");
                System.out.println("Your Searching element position is: "+(j+1));
                found = true;
            }
        }

        if (found==false) {
            System.out.println("Element not found");
        }
    }
}
