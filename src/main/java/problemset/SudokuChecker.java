package problemset;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Sudoku checker. The input file starts with N (1..5), followed by N*N lines,
 * each of them with N*N integers. The board is valid if every row, every column
 * and every NxN box contains all the numbers 1..N*N exactly once.
 * Only static methods, each of them at most 7-8 lines long.
 */
public class SudokuChecker {

    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "input.txt";
        try (Scanner scanner = new Scanner(new File(fileName))) {
            int n = scanner.nextInt();
            System.out.println(isValid(readBoard(scanner, n * n), n) ? "VALID" : "INVALID");
        } catch (FileNotFoundException e) {
            System.err.println("Error reading input file: " + e.getMessage());
        }
    }

    /** Reads a board with size x size integers. */
    static int[][] readBoard(Scanner scanner, int size) {
        int[][] board = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) board[row][col] = scanner.nextInt();
        }
        return board;
    }

    /** True if all the rows, all the columns and all the boxes are correct. */
    static boolean isValid(int[][] board, int n) {
        for (int i = 0; i < n * n; i++) {
            if (!isFull(board[i]) || !isFull(column(board, i)) || !isFull(box(board, i, n))) {
                return false;
            }
        }
        return true;
    }

    /** True if the group contains every number 1..length exactly once. */
    static boolean isFull(int[] group) {
        boolean[] seen = new boolean[group.length + 1];
        for (int value : group) {
            if (value < 1 || value > group.length || seen[value]) return false;
            seen[value] = true;
        }
        return true;
    }

    /** The column with the given index. */
    static int[] column(int[][] board, int col) {
        int[] result = new int[board.length];
        for (int row = 0; row < board.length; row++) result[row] = board[row][col];
        return result;
    }

    /** The k-th NxN box (counted row by row), as a one-dimensional array. */
    static int[] box(int[][] board, int k, int n) {
        int[] result = new int[n * n];
        for (int i = 0; i < n * n; i++) {
            result[i] = board[(k / n) * n + i / n][(k % n) * n + i % n];
        }
        return result;
    }
}
