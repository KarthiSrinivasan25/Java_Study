package String_Program;

import java.util.Scanner;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        String word = read.nextLine();

        char wordArr[] = word.toCharArray();

        for (int i = 0; i < wordArr.length; i++) {
            boolean alreadyCheck = false;
            int count = 0;
            for (int j = 0; j < i; j++) {
                if (wordArr[i] == wordArr[j]) {
                    alreadyCheck = true;
                    break;
                }
            }

            if (!alreadyCheck) {
                for (int k = 0; k < wordArr.length; k++) {
                    if (wordArr[i] == wordArr[k]) {
                        count++;
                    }
                }
                System.out.println(wordArr[i] + " - " + count);
            }

        }
    }
}
