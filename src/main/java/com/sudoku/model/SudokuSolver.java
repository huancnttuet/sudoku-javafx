package com.sudoku.model;

/**
 * SudokuSolver - Giải Sudoku sử dụng thuật toán Backtracking đơn giản
 */
public class SudokuSolver {
    private static final int SIZE = 9;
    private static final int EMPTY = 0;

    private long solvingTimeNanos;
    private int recursiveCalls;

    /**
     * Giải Sudoku puzzle
     */
    public boolean solve(SudokuBoard board) {
        if (board == null) {
            throw new IllegalArgumentException("Board cannot be null");
        }

        recursiveCalls = 0;
        long startTime = System.nanoTime();

        boolean result = solveBacktracking(board);

        solvingTimeNanos = System.nanoTime() - startTime;
        logPerformance();

        return result;
    }

    /**
     * Thuật toán Backtracking đệ quy - Phiên bản đơn giản
     */
    private boolean solveBacktracking(SudokuBoard board) {
        recursiveCalls++;

        // Duyệt qua tất cả các ô
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                // Tìm ô trống
                if (board.getCell(row, col) == EMPTY) {
                    // Thử các số từ 1 đến 9
                    for (int num = 1; num <= 9; num++) {
                        if (board.isValid(row, col, num)) {
                            board.setCell(row, col, num); // Gán thử

                            if (solveBacktracking(board)) { // Đệ quy
                                return true;
                            }

                            board.setCell(row, col, EMPTY); // Backtrack
                        }
                    }
                    return false; // Không số nào hợp lệ -> Quay lui
                }
            }
        }
        return true; // Không còn ô trống -> Đã giải xong
    }

    /**
     * Tìm một ô trống trong bảng
     * 
     * @param board Bảng Sudoku
     * @return Mảng [row, col] của ô trống đầu tiên, hoặc null nếu không có
     */
    private int[] findEmptyCell(SudokuBoard board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board.isEmpty(row, col)) {
                    return new int[] { row, col };
                }
            }
        }
        return null;
    }


    /**
     * Kiểm tra bảng Sudoku có hợp lệ không
     */
    public boolean isValidBoard(SudokuBoard board) {
        if (board == null) return false;

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                int value = board.getCell(row, col);
                if (value != EMPTY) {
                    board.setCell(row, col, EMPTY);
                    boolean valid = board.isValid(row, col, value);
                    board.setCell(row, col, value);
                    if (!valid) return false;
                }
            }
        }
        return true;
    }

    /**
     * Lấy thời gian giải (milliseconds)
     */
    public double getSolvingTimeMillis() {
        return solvingTimeNanos / 1_000_000.0;
    }

    /**
     * Lấy số lần đệ quy
     */
    public int getRecursiveCalls() {
        return recursiveCalls;
    }

    /**
     * Lấy thông tin hiệu năng
     */
    public String getPerformanceInfo() {
        return String.format("Thời gian: %.3f ms | Đệ quy: %,d lần",
                getSolvingTimeMillis(), recursiveCalls);
    }

    /**
     * Log thống kê
     */
    private void logPerformance() {
        System.out.println("========== SUDOKU SOLVER ==========");
        System.out.printf("Thời gian: %.3f ms%n", getSolvingTimeMillis());
        System.out.printf("Đệ quy: %,d lần%n", recursiveCalls);
        System.out.println("===================================");
    }
}
