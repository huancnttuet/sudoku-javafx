package com.sudoku.controller;

import com.sudoku.model.SudokuBoard;
import com.sudoku.model.SudokuSolver;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;

/**
 * SudokuController - Controller cho giao diện Sudoku
 * Xử lý logic UI, validation, và tương tác với solver
 */
public class SudokuController {

    @FXML
    private GridPane sudokuGrid;

    @FXML
    private Button solveButton;

    @FXML
    private Button generateButton;

    @FXML
    private Button resetButton;

    @FXML
    private Label statusLabel;

    @FXML
    private Label performanceLabel;

    private TextField[][] cells;
    private SudokuBoard sudokuBoard;
    private SudokuSolver solver;
    private int[][] initialBoard;

    /**
     * Initialize - được gọi tự động sau khi FXML được load
     */
    @FXML
    public void initialize() {
        sudokuBoard = new SudokuBoard();
        solver = new SudokuSolver();
        cells = new TextField[9][9];
        initialBoard = new int[9][9];

        createSudokuGrid();
        setupEventHandlers();
        loadSamplePuzzle();
    }

    /**
     * Tạo lưới 9x9 TextField cho Sudoku
     */
    private void createSudokuGrid() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                TextField cell = new TextField();
                cell.setPrefWidth(60);
                cell.setPrefHeight(60);
                cell.setAlignment(Pos.CENTER);
                cell.setStyle(getCellStyle(row, col));

                // Giới hạn input chỉ 1 ký tự
                cell.textProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal != null && newVal.length() > 1) {
                        cell.setText(newVal.substring(0, 1));
                    }
                    // Chỉ cho phép số từ 1-9 hoặc để trống
                    if (!newVal.matches("[1-9]?")) {
                        cell.setText(oldVal);
                    }
                });

                cells[row][col] = cell;
                sudokuGrid.add(cell, col, row);
            }
        }
    }

    /**
     * Lấy style cho cell dựa trên vị trí (tạo các khối 3x3)
     */
    private String getCellStyle(int row, int col) {
        String baseStyle = "-fx-font-size: 24px; -fx-font-weight: bold; ";

        // Tạo màu nền khác nhau cho các khối 3x3
        int blockRow = row / 3;
        int blockCol = col / 3;
        boolean isDarkBlock = (blockRow + blockCol) % 2 == 0;

        if (isDarkBlock) {
            baseStyle += "-fx-background-color: #E8F4F8; ";
        } else {
            baseStyle += "-fx-background-color: #FFFFFF; ";
        }

        // Thêm border đậm cho các khối 3x3
        String border = "-fx-border-color: ";
        border += (row % 3 == 0) ? "black " : "lightgray ";
        border += (col == 8) ? "black " : ((col % 3 == 2) ? "black " : "lightgray ");
        border += (row == 8) ? "black " : ((row % 3 == 2) ? "black " : "lightgray ");
        border += (col % 3 == 0) ? "black" : "lightgray";
        border += "; -fx-border-width: ";
        border += (row % 3 == 0) ? "2 " : "1 ";
        border += (col == 8) ? "2 " : ((col % 3 == 2) ? "2 " : "1 ");
        border += (row == 8) ? "2 " : ((row % 3 == 2) ? "2 " : "1 ");
        border += (col % 3 == 0) ? "2" : "1";

        return baseStyle + border + ";";
    }

    /**
     * Setup event handlers cho các nút
     */
    private void setupEventHandlers() {
        generateButton.setOnAction(e -> generateRandomPuzzle());
        solveButton.setOnAction(e -> solvePuzzle());
        resetButton.setOnAction(e -> resetToInitial());
    }

    /**
     * Load một puzzle mẫu để demo
     */
    private void loadSamplePuzzle() {
        int[][] sample = {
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

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (sample[row][col] != 0) {
                    cells[row][col].setText(String.valueOf(sample[row][col]));
                    cells[row][col].setStyle(cells[row][col].getStyle() + "-fx-text-fill: #000000;");
                    initialBoard[row][col] = sample[row][col];
                }
            }
        }

        statusLabel.setText("Puzzle mẫu đã được tải. Nhấn 'Giải' để tìm lời giải.");
        performanceLabel.setText("");
    }

    /**
     * Giải puzzle Sudoku
     */
    @FXML
    private void solvePuzzle() {
        // Đọc input từ UI vào board
        if (!readBoardFromUI()) {
            return;
        }

        // Kiểm tra tính hợp lệ của board
        if (!solver.isValidBoard(sudokuBoard)) {
            showAlert("Lỗi", "Puzzle không hợp lệ! Có ô bị trùng số.", Alert.AlertType.ERROR);
            statusLabel.setText("Puzzle không hợp lệ!");
            return;
        }

        // Disable các nút trong khi đang giải
        setButtonsDisabled(true);
        statusLabel.setText("Đang giải puzzle...");

        // Giải puzzle
        boolean solved = solver.solve(sudokuBoard);

        if (solved) {
            // Hiển thị kết quả
            displaySolution();
            statusLabel.setText("✓ Đã tìm thấy lời giải!");
            performanceLabel.setText(solver.getPerformanceInfo());
        } else {
            statusLabel.setText("✗ Không tìm thấy lời giải!");
            performanceLabel.setText("");
            showAlert("Không có lời giải", "Puzzle này không có lời giải hợp lệ.", Alert.AlertType.WARNING);
        }

        setButtonsDisabled(false);
    }

    /**
     * Đọc dữ liệu từ UI vào SudokuBoard
     */
    private boolean readBoardFromUI() {
        try {
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    String text = cells[row][col].getText().trim();
                    if (text.isEmpty()) {
                        sudokuBoard.setCell(row, col, 0);
                        initialBoard[row][col] = 0;
                    } else {
                        int value = Integer.parseInt(text);
                        if (value < 1 || value > 9) {
                            showAlert("Lỗi Input", "Giá trị phải từ 1-9 hoặc để trống.", Alert.AlertType.ERROR);
                            return false;
                        }
                        sudokuBoard.setCell(row, col, value);
                        initialBoard[row][col] = value;
                    }
                }
            }
            return true;
        } catch (NumberFormatException e) {
            showAlert("Lỗi Input", "Chỉ được nhập số từ 1-9.", Alert.AlertType.ERROR);
            return false;
        }
    }

    /**
     * Hiển thị lời giải lên UI
     */
    private void displaySolution() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int value = sudokuBoard.getCell(row, col);
                cells[row][col].setText(String.valueOf(value));

                // Tô màu khác cho các số được solver điền
                if (initialBoard[row][col] == 0) {
                    cells[row][col].setStyle(cells[row][col].getStyle() + "-fx-text-fill: #0066CC;");
                }
            }
        }
    }

    /**
     * Tạo đề bài Sudoku ngẫu nhiên
     */
    @FXML
    private void generateRandomPuzzle() {
        // Xóa bảng hiện tại
        sudokuBoard.clear();

        // Tạo một Sudoku hoàn chỉnh ngẫu nhiên
        if (!generateCompleteSudoku(0, 0)) {
            statusLabel.setText("Lỗi tạo đề bài!");
            return;
        }

        // Loại bỏ một số ô để tạo puzzle (giữ lại khoảng 25-35 ô)
        int cellsToKeep = 25 + (int) (Math.random() * 11); // 25-35
        removeRandomCells(cellsToKeep);

        // Cập nhật UI
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int value = sudokuBoard.getCell(row, col);
                if (value != 0) {
                    cells[row][col].setText(String.valueOf(value));
                    cells[row][col].setStyle(getCellStyle(row, col) + "-fx-text-fill: #000000;");
                    initialBoard[row][col] = value;
                } else {
                    cells[row][col].setText("");
                    cells[row][col].setStyle(getCellStyle(row, col));
                    initialBoard[row][col] = 0;
                }
            }
        }

        statusLabel.setText("Đã tạo đề bài mới! Nhấn 'Giải' để tìm lời giải.");
        performanceLabel.setText("");
    }

    /**
     * Tạo một Sudoku hoàn chỉnh ngẫu nhiên bằng backtracking
     */
    private boolean generateCompleteSudoku(int row, int col) {
        if (row == 9) {
            return true;
        }

        int nextRow = (col == 8) ? row + 1 : row;
        int nextCol = (col == 8) ? 0 : col + 1;

        // Tạo danh sách số ngẫu nhiên từ 1-9
        java.util.List<Integer> numbers = new java.util.ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            numbers.add(i);
        }
        java.util.Collections.shuffle(numbers);

        // Thử từng số ngẫu nhiên
        for (int num : numbers) {
            if (sudokuBoard.isValid(row, col, num)) {
                sudokuBoard.setCell(row, col, num);
                if (generateCompleteSudoku(nextRow, nextCol)) {
                    return true;
                }
                sudokuBoard.setCell(row, col, 0);
            }
        }

        return false;
    }

    /**
     * Loại bỏ các ô ngẫu nhiên để tạo puzzle
     */
    private void removeRandomCells(int cellsToKeep) {
        int totalCells = 81;
        int cellsToRemove = totalCells - cellsToKeep;

        java.util.List<Integer> positions = new java.util.ArrayList<>();
        for (int i = 0; i < totalCells; i++) {
            positions.add(i);
        }
        java.util.Collections.shuffle(positions);

        for (int i = 0; i < cellsToRemove; i++) {
            int pos = positions.get(i);
            int row = pos / 9;
            int col = pos % 9;
            sudokuBoard.setCell(row, col, 0);
        }
    }

    /**
     * Reset về trạng thái ban đầu (trước khi giải)
     */
    @FXML
    private void resetToInitial() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (initialBoard[row][col] != 0) {
                    cells[row][col].setText(String.valueOf(initialBoard[row][col]));
                    cells[row][col].setStyle(getCellStyle(row, col) + "-fx-text-fill: #000000;");
                } else {
                    cells[row][col].setText("");
                    cells[row][col].setStyle(getCellStyle(row, col));
                }
                sudokuBoard.setCell(row, col, initialBoard[row][col]);
            }
        }
        statusLabel.setText("Đã reset về trạng thái ban đầu.");
        performanceLabel.setText("");
    }

    /**
     * Enable/Disable các nút
     */
    private void setButtonsDisabled(boolean disabled) {
        solveButton.setDisable(disabled);
        generateButton.setDisable(disabled);
        resetButton.setDisable(disabled);
    }

    /**
     * Hiển thị alert dialog
     */
    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
