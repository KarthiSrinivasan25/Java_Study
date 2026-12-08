package Array_Program;

import java.util.Scanner;

public class largest_element  {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        // int value[] = {46, 89, 25, 40};
        // int temp =0;

        // for(int j=0; j<value.length; j++){
        //     if (value[j]>= temp) {
        //         temp = value[j];
        //     }
        // }

        // System.out.println("Largest Number is" + temp);

        int size = read.nextInt();
        int value[] = new int[size];
        
        for(int i = 0; i<size; i++){
            value[i] = read.nextInt();
        }

        int temp = value[0];
        for(int j =0; j<value.length;j++){
            if (value[j]>=temp) {
                temp = value[j];
            }
        }

        System.out.println("Latgest Element is: " + temp );
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       
    }
}
