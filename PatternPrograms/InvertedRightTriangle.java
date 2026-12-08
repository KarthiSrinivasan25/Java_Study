package PatternPrograms;

import java.util.Scanner;

public class InvertedRightTriangle {
      public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int n = read.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=0;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
