package com.sudoku;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * SudokuApplication - Main JavaFX Application
 * Khởi động ứng dụng Sudoku Solver với giao diện JavaFX
 */
public class SudokuApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load FXML layout
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/sudoku.fxml"));
        Parent root = loader.load();

        // Cấu hình Stage
        primaryStage.setTitle("Sudoku Solver - Backtracking Algorithm");
        primaryStage.setScene(new Scene(root, 650, 750));
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
