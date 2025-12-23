import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // Initialize board
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                board[i][j] = ' ';
            }
        }

        char player = 'x';
        boolean gameOver = false;
        int moves = 0;

        Scanner scanner = new Scanner(System.in);

        while(!gameOver){
            printBoard(board);
            System.out.println("Player " + player);
            System.out.print("Enter row (0-2) = ");
            int row = scanner.nextInt();
            System.out.print("Enter column (0-2) = ");
            int col = scanner.nextInt();

            // Bounds check
            if(row < 0 || row >= 3 || col < 0 || col >= 3){
                System.out.println("Invalid position! Try again.");
                continue;
            }

            if(board[row][col] == ' '){
                board[row][col] = player;
                moves++;

                if(haveWon(board, player)){
                    printBoard(board);
                    System.out.println("Player " + player + " has won 🎉");
                    gameOver = true;
                }
                else if(moves == 9){
                    printBoard(board);
                    System.out.println("Game Draw 🤝");
                    gameOver = true;
                }
                else{
                    player = (player == 'x') ? 'o' : 'x';
                }
            }
            else{
                System.out.println("Invalid move! Cell already occupied.");
            }
        }
        scanner.close();
    }

    public static boolean haveWon(char[][] board, char player){
        // Rows
        for(int i = 0; i < 3; i++){
            if(board[i][0] == player && board[i][1] == player && board[i][2] == player)
                return true;
        }

        // Columns
        for(int j = 0; j < 3; j++){
            if(board[0][j] == player && board[1][j] == player && board[2][j] == player)
                return true;
        }

        // Diagonals
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player)
            return true;

        if(board[0][2] == player && board[1][1] == player && board[2][0] == player)
            return true;

        return false;
    }

    public static void printBoard(char[][] board) {

        System.out.println("  0   1   2");

        for(int row = 0; row < 3; row++){
            System.out.print(row + " ");

            for(int col = 0; col < 3; col++){
                System.out.print(board[row][col]);

                if(col < 2){
                    System.out.print(" | ");
                }
            }
            System.out.println();

            if(row < 2){
                System.out.println(" ---+---+---");
            }
        }
    }

}
