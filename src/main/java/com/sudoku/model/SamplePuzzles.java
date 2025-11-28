package com.sudoku.model;

/**
 * SamplePuzzles - Collection of Sudoku puzzles for testing
 * Bộ sưu tập các puzzle mẫu với nhiều mức độ khác nhau
 */
public class SamplePuzzles {

    /**
     * Easy puzzle - Dễ giải, nhiều số đã cho
     */
    public static int[][] getEasyPuzzle() {
        return new int[][] {
                { 5, 3, 0, 0, 7, 0, 0, 0, 0 },
                { 6, 0, 0, 1, 9, 5, 0, 0, 0 },
                { 0, 9, 8, 0, 0, 0, 0, 6, 0 },
                { 8, 0, 0, 0, 6, 0, 0, 0, 3 },
                { 4, 0, 0, 8, 0, 3, 0, 0, 1 },
                { 7, 0, 0, 0, 2, 0, 0, 0, 6 },
                { 0, 6, 0, 0, 0, 0, 2, 8, 0 },
                { 0, 0, 0, 4, 1, 9, 0, 0, 5 },
                { 0, 0, 0, 0, 8, 0, 0, 7, 9 }
        };
    }

    /**
     * Medium puzzle - Trung bình
     */
    public static int[][] getMediumPuzzle() {
        return new int[][] {
                { 0, 0, 0, 6, 0, 0, 4, 0, 0 },
                { 7, 0, 0, 0, 0, 3, 6, 0, 0 },
                { 0, 0, 0, 0, 9, 1, 0, 8, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 5, 0, 1, 8, 0, 0, 0, 3 },
                { 0, 0, 0, 3, 0, 6, 0, 4, 5 },
                { 0, 4, 0, 2, 0, 0, 0, 6, 0 },
                { 9, 0, 3, 0, 0, 0, 0, 0, 0 },
                { 0, 2, 0, 0, 0, 0, 1, 0, 0 }
        };
    }

    /**
     * Hard puzzle - Khó, ít số đã cho
     */
    public static int[][] getHardPuzzle() {
        return new int[][] {
                { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 3, 0, 8, 5 },
                { 0, 0, 1, 0, 2, 0, 0, 0, 0 },
                { 0, 0, 0, 5, 0, 7, 0, 0, 0 },
                { 0, 0, 4, 0, 0, 0, 1, 0, 0 },
                { 0, 9, 0, 0, 0, 0, 0, 0, 0 },
                { 5, 0, 0, 0, 0, 0, 0, 7, 3 },
                { 0, 0, 2, 0, 1, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 4, 0, 0, 0, 9 }
        };
    }

    /**
     * Very Hard puzzle - Rất khó
     */
    public static int[][] getVeryHardPuzzle() {
        return new int[][] {
                { 0, 0, 0, 0, 0, 0, 0, 1, 2 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 3 },
                { 0, 0, 2, 3, 0, 0, 4, 0, 0 },
                { 0, 0, 1, 8, 0, 0, 0, 0, 5 },
                { 0, 6, 0, 0, 7, 0, 8, 0, 0 },
                { 0, 0, 0, 0, 0, 9, 0, 0, 0 },
                { 0, 0, 8, 5, 0, 0, 0, 0, 0 },
                { 9, 0, 0, 0, 4, 0, 5, 0, 0 },
                { 4, 7, 0, 0, 0, 6, 0, 0, 0 }
        };
    }

    /**
     * Expert puzzle - Chuyên gia
     */
    public static int[][] getExpertPuzzle() {
        return new int[][] {
                { 8, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 3, 6, 0, 0, 0, 0, 0 },
                { 0, 7, 0, 0, 9, 0, 2, 0, 0 },
                { 0, 5, 0, 0, 0, 7, 0, 0, 0 },
                { 0, 0, 0, 0, 4, 5, 7, 0, 0 },
                { 0, 0, 0, 1, 0, 0, 0, 3, 0 },
                { 0, 0, 1, 0, 0, 0, 0, 6, 8 },
                { 0, 0, 8, 5, 0, 0, 0, 1, 0 },
                { 0, 9, 0, 0, 0, 0, 4, 0, 0 }
        };
    }

    /**
     * Already solved puzzle - Để test
     */
    public static int[][] getSolvedPuzzle() {
        return new int[][] {
                { 5, 3, 4, 6, 7, 8, 9, 1, 2 },
                { 6, 7, 2, 1, 9, 5, 3, 4, 8 },
                { 1, 9, 8, 3, 4, 2, 5, 6, 7 },
                { 8, 5, 9, 7, 6, 1, 4, 2, 3 },
                { 4, 2, 6, 8, 5, 3, 7, 9, 1 },
                { 7, 1, 3, 9, 2, 4, 8, 5, 6 },
                { 9, 6, 1, 5, 3, 7, 2, 8, 4 },
                { 2, 8, 7, 4, 1, 9, 6, 3, 5 },
                { 3, 4, 5, 2, 8, 6, 1, 7, 9 }
        };
    }

    /**
     * Invalid puzzle - Có duplicate trong row
     */
    public static int[][] getInvalidPuzzle() {
        return new int[][] {
                { 5, 5, 0, 0, 7, 0, 0, 0, 0 }, // 2 số 5 trong cùng row
                { 6, 0, 0, 1, 9, 5, 0, 0, 0 },
                { 0, 9, 8, 0, 0, 0, 0, 6, 0 },
                { 8, 0, 0, 0, 6, 0, 0, 0, 3 },
                { 4, 0, 0, 8, 0, 3, 0, 0, 1 },
                { 7, 0, 0, 0, 2, 0, 0, 0, 6 },
                { 0, 6, 0, 0, 0, 0, 2, 8, 0 },
                { 0, 0, 0, 4, 1, 9, 0, 0, 5 },
                { 0, 0, 0, 0, 8, 0, 0, 7, 9 }
        };
    }

    /**
     * Empty puzzle - Tất cả ô trống
     */
    public static int[][] getEmptyPuzzle() {
        return new int[9][9];
    }

    /**
     * Print puzzle ra console
     */
    public static void printPuzzle(int[][] puzzle, String name) {
        System.out.println("\n" + name + ":");
        System.out.println("─────────────────────────");
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("──────┼───────┼──────");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(puzzle[i][j] == 0 ? ". " : puzzle[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("─────────────────────────");
    }

    /**
     * Demo tất cả puzzles
     */
    public static void main(String[] args) {
        printPuzzle(getEasyPuzzle(), "EASY PUZZLE");
        printPuzzle(getMediumPuzzle(), "MEDIUM PUZZLE");
        printPuzzle(getHardPuzzle(), "HARD PUZZLE");
        printPuzzle(getVeryHardPuzzle(), "VERY HARD PUZZLE");
        printPuzzle(getExpertPuzzle(), "EXPERT PUZZLE");
        printPuzzle(getSolvedPuzzle(), "SOLVED PUZZLE");
        printPuzzle(getInvalidPuzzle(), "INVALID PUZZLE");
        printPuzzle(getEmptyPuzzle(), "EMPTY PUZZLE");
    }
}
