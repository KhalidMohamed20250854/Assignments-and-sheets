import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        char[][] board = new char[3][3];
        
        System.out.print("Enter 9 cells (X or O): ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = s.next().charAt(0);
            }
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + (j == 2 ? "" : " "));
            }
            System.out.println();
        }
        
        int xCount = 0;
        int oCount = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 'X' || board[i][j] == 'x') {
                    xCount++;
                } else if (board[i][j] == 'O' || board[i][j] == 'o') {
                    oCount++;
                }
            }
        }
        System.out.println("X count: " + xCount);
        System.out.println("O count: " + oCount);
        
        boolean hasFullXRow = false;
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == 'X' || board[i][0] == 'x') &&
                (board[i][1] == 'X' || board[i][1] == 'x') &&
                (board[i][2] == 'X' || board[i][2] == 'x')) {
                hasFullXRow = true;
                break;
            }
        }
        
        if (hasFullXRow) {
            System.out.println("X has a full row");
        } else {
            System.out.println("No full X row");
        }
    }
}
