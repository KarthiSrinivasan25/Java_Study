package Array_Program;

import java.util.Scanner;

public class OddEvenCount {
    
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
                even++;
            }else{
                odd++;
            }
        }

        System.out.println("Even Count: " + even);
        System.out.println("Odd Count: " + odd);
    }
}
