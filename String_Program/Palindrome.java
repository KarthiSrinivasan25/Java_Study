package String_Program;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        String word = read.next();
        String temp = "";
        for(int i = 0; i<word.length(); i++){
            temp = word.charAt(i) + temp;
        }

        if (word.equals(temp)) {
            System.out.println("Its Palindrome");
        }else{
            System.out.println("Its Not a palindrome");
        }
    }
}
