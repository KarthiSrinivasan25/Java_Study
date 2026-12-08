package Array_Program;

import java.util.Scanner;

public class Second_Smallest_Element {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int size = read.nextInt();
        int value[] = new int[size];

        for(int i = 0; i<size; i++){
            value[i] = read.nextInt();
        }

        int first = value[0];
        int second = Integer.MAX_VALUE;

        for(int j = 0; j<value.length; j++){
            if (value[j]<first) {
                second = first;
                first = value[j];
            }else if(value[j]< second && value[j]>first){
                second = value[j];
            }
        }

        if (second == Integer.MAX_VALUE) {
    System.out.println("Second Smallest Element Not Found");
} else {
    System.out.println(second);
}

       
    }
}
