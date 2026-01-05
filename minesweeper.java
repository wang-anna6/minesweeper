import java.util.Scanner;

public class minesweeper {
    static int[][] field = new int[10][10];
    static boolean[][] revealed = new boolean[10][10];
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        placeMines();
        setfield();
        
        while (!checkWin()) {
            display();
            String input = in.nextLine();
            int r = Integer.valueOf(input.substring(0,1));
            int c = Integer.valueOf(input.substring(input.length()-1));
            if (checkMine(r, c)) {
                explode();
                break;
            }
            reveal(r, c);
        }
        
        if (checkWin()) {
            System.out.println("You Won.");
        }
    
        
        
    }
    
    public static void placeMines() {
        for (int i = 0; i < 10; i++) {
            int r = (int) (Math.random() * 10);
            int c = (int) (Math.random() * 10);
            if (field[r][c] != -1) field[r][c] = -1;
            else i--;
        }
    }
    
    public static void setfield() {
        for (int r = 0; r < field.length; r++) {
            for (int c = 0; c < field[0].length; c++) {
                if (field[r][c] != -1) field[r][c] = setblock(r, c);
            }
        }
    }
    public static int setblock(int r, int c) {
        int val = field[r][c];
        int count = 0;
        if (val == -1) return -1;
        for (int row = r-1; row <= r+1; row++) {
            for (int col = c-1; col <= c+1; col++) {
                if (row>=0 && row < field.length && col >= 0 && col < field[0].length) {
                    if (field[row][col] == -1) count++;
                }
            }
        }
        return count;
    }
    
    public static void display() {
        for (int r = 0; r < field.length; r++) {
            for (int c = 0; c < field[0].length; c++) {
                if (revealed[r][c]) System.out.print(field[r][c] + " ");
                else System.out.print("? ");
            }
            System.out.println();
        }
    }
    
    public static void reveal(int r, int c) {
        revealed[r][c] = true;
        
        if (field[r][c] == 0) {
            for (int row = r-1; row <= r+1; row++) {
            for (int col = c-1; col <= c+1; col++) {
                if (row == r && col == c) continue;
                if (row>=0 && row < field.length && col >= 0 && col < field[0].length) {
                    reveal(row,col);
                }
            }
        }
        }
    }
    
    public static boolean checkWin() {
        for (int r = 0; r < field.length; r++) {
            for (int c = 0; c < field[0].length; c++) {
                if (field[r][c] == -1 && !revealed[r][c]) return false;
            }
        }
        return true;
    }
    
    public static boolean checkMine(int r, int c) {
        return field[r][c] == -1;
    }
    
    public static void explode() {
        System.out.println("Game Over");
        for (int r = 0; r < field.length; r++) {
            for (int c = 0; c < field[0].length; c++) {
                if (field[r][c] == -1) System.out.print("@ ");
                else System.out.print(field[r][c] + " ");
            }
            System.out.println();
        }
    }
}