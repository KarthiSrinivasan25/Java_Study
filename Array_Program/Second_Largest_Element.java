package Array_Program;

import java.util.Scanner;

public class Second_Largest_Element {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int size = read.nextInt();
        int value[] = new int[size];
        for(int i=0; i<size; i++){
            value[i] = read.nextInt();
        }

        int first = value[0];
        int second_ele = Integer.MIN_VALUE;

        for(int j=0; j<value.length; j++){
            if (value[j] > first) {
                second_ele = first;
                first = value[j];
            }else if (value[j] > second_ele && value[j] < first){
                second_ele = value[j];
            }
        }

       
        System.out.println(second_ele);
    }
}
