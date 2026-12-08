package Array_Program;

import java.util.Scanner;

public class OddEvenArray {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int size = read.nextInt();
        int value[] = new int[size];

        for(int i = 0; i<size; i++){
            value[i] = read.nextInt();
        }

        int odd= 0, even =0;

        for(int j = 0; j<value.length; j++){
            if(value[j]%2==0){
                even = even+value[j];
            }else{
                odd = odd+value[j];
            }
        }

        System.out.println("Even total: " + even);
        System.out.println("Odd total: " + odd);
    }
}
