package String_Program;

import java.util.Scanner;

public class RemoveSpace {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        String word = read.nextLine();
        char remove;
        String store = "";

        // String word2[] = word.split(" ");
        // for(int i = 0; i<word2.length; i++){
        //     remove = remove + word2[i];
        // }

        // System.out.println(remove);
        for(int i = 0; i<word.length(); i++){
          
            remove = word.charAt(i);
              if (remove!=' ') {
                store = store + remove;
            }
        }

      System.out.println(store);

    }
}
