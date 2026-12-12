package String_Program;

import java.util.Scanner;

public class DuplicateCharacter {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        String word = read.nextLine();
        char temp, temp2, temp3;
        for (int i = 0; i < word.length(); i++) {
            temp = word.charAt(i);
            int count = 0;

            boolean alreadyCheck = false;

            for (int k = 0; k < i; k++) {
                temp3 = word.charAt(k);
                if (temp==temp3) {
                    
                        alreadyCheck = true;
                    break;
                    
                }
                
            }

            if (alreadyCheck == false) {
                for (int j = 0; j < word.length(); j++) {
                    temp2 = word.charAt(j);

                    if (temp == temp2) {
                        count++;
                    }
                }
                if (count > 1) {
                    System.out.println(temp + " - " + count);
                }
            }

        }
    }
}