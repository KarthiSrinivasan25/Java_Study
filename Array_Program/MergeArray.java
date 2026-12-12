package Array_Program;

import java.util.Scanner;

public class MergeArray {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the Array size 1:");
        int size1 = read.nextInt();
        int value[] = new int[size1];
        System.out.println("Enter first array elements");
        for (int i = 0; i < value.length; i++) {
            value[i] = read.nextInt();
        }
        System.out.println("Enter the Array size 2:");
        int size2 = read.nextInt();
        int value2[] = new int[size2];
        System.out.println("Enter second array elements");
        for (int j = 0; j < value2.length; j++) {
            value2[j] = read.nextInt();
        }

        int size3 = size1 + size2;
        int storeArray[] = new int[size3];

        for (int f = 0; f < value.length; f++) {

            storeArray[f] = value[f];

        }

        for (int s = value.length; s < size3; s++) {

            int temp = s - value.length;
            storeArray[s] = value2[temp];

        }

        System.out.println("Merged Arrar:");
        for (int o = 0; o < storeArray.length; o++) {
            System.out.println(storeArray[o]);
        }

      
    }
}
