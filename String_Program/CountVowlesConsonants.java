package String_Program;
import java.util.regex.*;
import java.util.Scanner;

public class CountVowlesConsonants {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        String word = read.nextLine();
        char temp;
        int vowels = 0, consonants = 0, number = 0, other = 0;
        for(int i = 0; i<word.length(); i++){
            temp = word.charAt(i);
            if ((temp == 'A' || temp == 'a') || (temp == 'E' || temp == 'e') || (temp == 'I' || temp == 'i') || (temp == 'O' || temp == 'o') || (temp == 'U' || temp == 'u') ) {
                vowels++;
            }else if(Character.isAlphabetic(temp)){
                consonants++;
            }else if (Character.isDigit(temp)) {
                number++;
            } else {
                other++;
            }
        }
        System.out.println("Vowles count: " + vowels);
        System.out.println("Consonants count: " + consonants);
        System.out.println("Number count: " + number);
        System.out.println("Other count: "+ other);
    }
}
