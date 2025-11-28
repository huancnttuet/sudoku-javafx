package com.sudoku;

import com.sudoku.model.SudokuBoard;
import com.sudoku.model.SudokuSolver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * SudokuSolverTest - JUnit test cases cho SudokuSolver
 * Test các trường hợp: valid puzzles, invalid puzzles, empty board, performance
 */
class SudokuSolverTest {

    private SudokuSolver solver;

    @BeforeEach
    void setUp() {
        solver = new SudokuSolver();
    }

    @Test
    @DisplayName("Test giải puzzle hợp lệ - Easy")
    void testSolveValidPuzzleEasy() {
        int[][] puzzle = {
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

        SudokuBoard board = new SudokuBoard(puzzle);
        boolean solved = solver.solve(board);

        assertTrue(solved, "Puzzle should be solvable");
        assertTrue(board.isSolved(), "Board should be completely filled");
        assertTrue(solver.isValidBoard(board), "Solution should be valid");

        System.out.println("Easy puzzle solved:");
        System.out.println(board);
    }

    @Test
    @DisplayName("Test giải puzzle hợp lệ - Medium")
    void testSolveValidPuzzleMedium() {
        int[][] puzzle = {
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

        SudokuBoard board = new SudokuBoard(puzzle);
        boolean solved = solver.solve(board);

        assertTrue(solved, "Medium puzzle should be solvable");
        assertTrue(board.isSolved(), "Board should be completely filled");
        assertTrue(solver.isValidBoard(board), "Solution should be valid");

        System.out.println("Medium puzzle solved:");
        System.out.println(board);
    }

    @Test
    @DisplayName("Test giải puzzle hợp lệ - Hard")
    void testSolveValidPuzzleHard() {
        int[][] puzzle = {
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

        SudokuBoard board = new SudokuBoard(puzzle);
        boolean solved = solver.solve(board);

        assertTrue(solved, "Hard puzzle should be solvable");
        assertTrue(board.isSolved(), "Board should be completely filled");
        assertTrue(solver.isValidBoard(board), "Solution should be valid");

        System.out.println("Hard puzzle solved:");
        System.out.println(board);
    }

    @Test
    @DisplayName("Test puzzle không có lời giải")
    void testUnsolvablePuzzle() {
        // Puzzle không hợp lệ - có 2 số 5 trong cùng một hàng
        int[][] puzzle = {
                { 5, 5, 0, 0, 7, 0, 0, 0, 0 },
                { 6, 0, 0, 1, 9, 5, 0, 0, 0 },
                { 0, 9, 8, 0, 0, 0, 0, 6, 0 },
                { 8, 0, 0, 0, 6, 0, 0, 0, 3 },
                { 4, 0, 0, 8, 0, 3, 0, 0, 1 },
                { 7, 0, 0, 0, 2, 0, 0, 0, 6 },
                { 0, 6, 0, 0, 0, 0, 2, 8, 0 },
                { 0, 0, 0, 4, 1, 9, 0, 0, 5 },
                { 0, 0, 0, 0, 8, 0, 0, 7, 9 }
        };

        SudokuBoard board = new SudokuBoard(puzzle);
        boolean isValid = solver.isValidBoard(board);

        assertFalse(isValid, "Board with duplicate numbers should be invalid");
    }

    @Test
    @DisplayName("Test bảng trống")
    void testEmptyBoard() {
        SudokuBoard board = new SudokuBoard();
        boolean solved = solver.solve(board);

        assertTrue(solved, "Empty board should be solvable");
        assertTrue(board.isSolved(), "Board should be completely filled");
        assertTrue(solver.isValidBoard(board), "Solution should be valid");

        System.out.println("Empty board solved:");
        System.out.println(board);
    }

    @Test
    @DisplayName("Test bảng đã được giải")
    void testAlreadySolvedBoard() {
        int[][] puzzle = {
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

        SudokuBoard board = new SudokuBoard(puzzle);
        boolean solved = solver.solve(board);

        assertTrue(solved, "Already solved board should return true");
        assertTrue(board.isSolved(), "Board should still be solved");
        assertTrue(solver.isValidBoard(board), "Board should be valid");
    }

    @Test
    @DisplayName("Test performance - đo thời gian giải")
    void testPerformance() {
        int[][] puzzle = {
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

        SudokuBoard board = new SudokuBoard(puzzle);
        solver.solve(board);

        double timeMs = solver.getSolvingTimeMillis();
        int calls = solver.getRecursiveCalls();

        System.out.println("Performance Test:");
        System.out.println("  Time: " + timeMs + " ms");
        System.out.println("  Recursive calls: " + calls);

        assertTrue(timeMs >= 0, "Time should be non-negative");
        assertTrue(calls > 0, "Should have made recursive calls");

        // Thời gian giải không nên quá lâu (dưới 5 giây cho puzzle khó)
        assertTrue(timeMs < 5000, "Should solve within 5 seconds");
    }

    @Test
    @DisplayName("Test SudokuBoard validation methods")
    void testBoardValidation() {
        SudokuBoard board = new SudokuBoard();

        // Test empty cell
        assertTrue(board.isEmpty(0, 0), "New cell should be empty");

        // Test setting and getting
        board.setCell(0, 0, 5);
        assertEquals(5, board.getCell(0, 0), "Should get the value that was set");
        assertFalse(board.isEmpty(0, 0), "Cell should not be empty after setting");

        // Test isValid
        assertTrue(board.isValid(0, 1, 5), "Different column should be valid");
        assertFalse(board.isValid(0, 1, 5), "Same value in same row should be invalid after placement");

        board.setCell(0, 1, 5);
        assertFalse(board.isValid(0, 0, 5), "Duplicate in row should be invalid");
    }

    @Test
    @DisplayName("Test clone functionality")
    void testClone() {
        int[][] puzzle = {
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

        SudokuBoard original = new SudokuBoard(puzzle);
        SudokuBoard cloned = original.clone();

        // Modify cloned board
        cloned.setCell(0, 2, 9);

        // Original should not be affected
        assertNotEquals(original.getCell(0, 2), cloned.getCell(0, 2),
                "Modifying clone should not affect original");
    }

    @Test
    @DisplayName("Test benchmark - nhiều puzzles")
    void testBenchmark() {
        int[][] puzzle1 = {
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

        int[][] puzzle2 = {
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

        System.out.println("\n=== BENCHMARK TEST ===");

        // Test puzzle 1
        SudokuBoard board1 = new SudokuBoard(puzzle1);
        solver.solve(board1);
        System.out.println("Puzzle 1: " + solver.getPerformanceInfo());

        // Test puzzle 2
        SudokuBoard board2 = new SudokuBoard(puzzle2);
        solver.solve(board2);
        System.out.println("Puzzle 2: " + solver.getPerformanceInfo());

        System.out.println("======================\n");
    }
}
