package Array_Program;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int size = read.nextInt();
        int value[] = new int[size];

        for(int i = 0; i<value.length; i++){
            value[i] = read.nextInt();
        }



        for(int j = value.length-1; j>=0; j--){
             System.out.print(value[j]);
        }

       
    }
}
