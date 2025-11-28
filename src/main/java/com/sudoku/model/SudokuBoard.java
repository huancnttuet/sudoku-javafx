package com.sudoku.model;

/**
 * SudokuBoard - Bảng Sudoku 9x9 đơn giản
 */
public class SudokuBoard {
    private static final int SIZE = 9;
    private static final int EMPTY = 0;
    private int[][] board;

    public SudokuBoard() {
        board = new int[SIZE][SIZE];
    }

    public SudokuBoard(int[][] initialBoard) {
        this.board = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(initialBoard[i], 0, this.board[i], 0, SIZE);
        }
    }

    public int getCell(int row, int col) {
        return board[row][col];
    }

    public void setCell(int row, int col, int value) {
        board[row][col] = value;
    }

    /**
     * Kiểm tra số hợp lệ tại vị trí (row, col)
     */
    public boolean isValid(int row, int col, int num) {
        // Kiểm tra hàng
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == num) return false;
        }

        // Kiểm tra cột
        for (int i = 0; i < SIZE; i++) {
            if (board[i][col] == num) return false;
        }

        // Kiểm tra khối 3x3
        int boxRow = row - row % 3;
        int boxCol = col - col % 3;
        for (int i = boxRow; i < boxRow + 3; i++) {
            for (int j = boxCol; j < boxCol + 3; j++) {
                if (board[i][j] == num) return false;
            }
        }

        return true;
    }

    public boolean isEmpty(int row, int col) {
        return board[row][col] == EMPTY;
    }

    public void clear() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    public SudokuBoard clone() {
        return new SudokuBoard(this.board);
    }

    public int[][] getBoard() {
        int[][] copy = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(board[i], 0, copy[i], 0, SIZE);
        }
        return copy;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < SIZE; i++) {
            if (i % 3 == 0 && i != 0) {
                sb.append("- - - - - - - - - - -\n");
            }
            for (int j = 0; j < SIZE; j++) {
                if (j % 3 == 0 && j != 0) sb.append("| ");
                sb.append(board[i][j] == EMPTY ? ". " : board[i][j] + " ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static int getSize() {
        return SIZE;
    }
}
