package rebrin.ad241.lab6;

/*
 * @(#)ProgrammerCalc.java
 *
 * Лабораторна робота №6
 * Тема: Розробка GUI. Принцип роботи GUI. Бібліотека JavaFX
 * @author Ребрин Володимир
 * @version 1.0 2025/11/07
 * Група: АД-241
 */

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ProgrammerCalc extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #EDF0F2;");

        // Меню
        MenuBar menuBar = CalcMenuBar.create();
        root.setTop(menuBar);

        // Центральний контент
        VBox centerContent = new VBox(10);

        // Поле результату
        TextArea resultArea = ResultArea.create();
        centerContent.getChildren().add(resultArea);

        // Панель з кнопками
        HBox buttonsPanel = new HBox(10);
        buttonsPanel.getChildren().add(LeftPanel.create());
        buttonsPanel.getChildren().add(CenterButtons.create());
        buttonsPanel.getChildren().add(RightPanel.create());

        centerContent.getChildren().add(buttonsPanel);
        root.setCenter(centerContent);

        // Створення сцени
        Scene scene = new Scene(root, 900, 600);

        primaryStage.setTitle("Калькулятор");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
