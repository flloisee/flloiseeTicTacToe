import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static char blank = '_';
    static char[][] ttt = {{blank, blank, blank}, {blank, blank, blank}, {blank, blank, blank}};
    static int turnCount = 0;

    static enum Turn {
        xTurn,
        oTurn
    }
    static Turn myTurn = Turn.xTurn;

    static void dispBoard(char[][] board) {
        System.out.printf("\nBoard: \n");
        for (char[] row : board) {
            for (char col : row) {
                System.out.print(col + " ");
            }
            System.out.println("");
        }
    }

    // get element
    static char X() {
        System.out.printf("\nIt\'s X\'s turn!\n");
        char x = 'X';
        return x;
    }
    static char O() {
        System.out.printf("\nIt's O's turn!\n");
        char o = 'O';
        return o;
    }

    // decide who's turn is it
    static void turn() {
        // default enum
        switch (myTurn) {
            case xTurn:
                myTurn = Turn.oTurn;
                char x = X();
                putBoardElem(x);
                break;
            case oTurn:
                myTurn = Turn.xTurn;
                char o = O();
                putBoardElem(o);
                break;
        }
    }

    // replace board elements, including setting where to put it
    static void putBoardElem(char elem) {
        // get indexes
        int row = 0, col = 0;
        
        boolean repeat = true;
        while (repeat) {
            // Row
            while (row == 0) {
                try {
                    System.out.printf("\nRow: ");
                    row = sc.nextInt();
                    sc.nextLine();
                } catch (Exception e) {
                    System.out.println("Invalid input!");
                    sc.nextLine();
                }
            }
            if (row > 3 || row < 1) {
                System.out.println("Invalid input! Enter 1 to 3.");
                   row = 0;
                continue;
            } 

            while (col == 0) {
                try {
                    System.out.printf("\nColumn: ");
                    col = sc.nextInt(); 
                    sc.nextLine();
                } catch (Exception e) {
                    System.out.println("Invalid input!");
                    sc.nextLine();
                }
            }
            if (col > 3 || col < 1) {
                System.out.println("Invalid input! Enter 1 to 3.");
                col = 0;
                continue;
            } else {
                // checker if current elem exists
                if (ifExists(row, col) == true) {
                    System.out.printf("\nElement already exists at %d, %d.\n", row, col);
                    row = col = 0;
                    continue;
                } else {
                    break;
                }
            }
        }

        ttt[row - 1][col - 1] = elem;
        turnCount++;
        if (turnCount >= 5) {
            winCheck(elem);
        }
        dispBoard(ttt);
        if (win == false) {
            turn();
        }
    }

    // check existing
    static boolean ifExists(int row, int col) {
        if ('X' == ttt[row - 1][col - 1] || 'O' == ttt[row - 1][col - 1]) {
            return true;
        } else {
            return false;
        }
        
    }

    static boolean win = false;
    // check who wins
    static void winCheck(char elem) {
        // horizontal
        for (int i = 0; i < ttt.length; i++) {
            if (ttt[i][0] == elem && ttt[i][1] == elem && ttt[i][2] == elem) {
                System.out.println(elem + " wins!");
                System.out.println("It took " + turnCount + " turns!");
                win = true;
                break;
            }
        }
        
       // vertical
       for (int i = 0; i < ttt.length; i++) {
            if (ttt[0][i] == elem && ttt[1][i] == elem && ttt[2][i] == elem) {
                System.out.println(elem + " wins!");
                System.out.println("It took " + turnCount + " turns!");
                win = true;
                break;
            }
       }

       // diagonal
       for (int i = 0; i < ttt.length; i++) {
            if (ttt[0][0] == elem && ttt[1][1] == elem && ttt[2][2] == elem) {
                System.out.println(elem + " wins!");
                System.out.println("It took " + turnCount + " turns!");
                win = true;
                break;
            }
            if (ttt[2][0] == elem && ttt[1][1] == elem && ttt[0][2] == elem) {
                System.out.println(elem + " wins!");
                System.out.println("It took " + turnCount + " turns!");
                win = true;
                break;
            }
       }
    }

    public static void main(String[] args) {
        System.out.printf("Tic Tac Toe by flloisee.visuals\n\n");
        dispBoard(ttt);
        String repeat = null;
        do {
            turn();

            System.out.print("Another round? Y or N: ");
            repeat = sc.nextLine().trim();
        } while (repeat.equalsIgnoreCase("y"));
    }
}
