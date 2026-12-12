package String_Program;

import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        String word = read.nextLine();
        String wordArr[] = word.split("\\s+");
        int count = 0;
        count = wordArr.length;
        // for(int i = 0; i<wordArr.length; i++ ){
        //     count++;
        // }


        //  if (!word.isEmpty()) {
        //     String wordArr[] = word.split("\\s+");
        //     count = wordArr.length;
        // }
        System.out.println("Counted Words: " + count);
    }
}
