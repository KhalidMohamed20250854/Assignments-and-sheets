import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        char[][] grid = new char[3][4];
        
        System.out.println("Enter 3 words (4 letters each):");
        for (int i = 0; i < 3; i++) {
            String word = s.next();
            for (int j = 0; j < 4; j++) {
                grid[i][j] = word.charAt(j);
            }
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(grid[i][j] + (j == 3 ? "" : " "));
            }
            System.out.println();
        }
        
        System.out.print("Columns: ");
        for (int j = 0; j < 4; j++) {
            String colWord = "";
            for (int i = 0; i < 3; i++) {
                colWord = colWord.concat(String.valueOf(grid[i][j]));
            }
            System.out.print(colWord + (j == 3 ? "" : " "));
        }
        System.out.println();
        
        int vowelCount = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if ("aeiou".indexOf(grid[i][j]) != -1) {
                    vowelCount++;
                }
            }
        }
        System.out.println("Vowels: " + vowelCount);
    }
}
