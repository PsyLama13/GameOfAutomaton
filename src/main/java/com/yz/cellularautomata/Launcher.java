package com.yz.cellularautomata;

import com.yz.cellularautomata.elementary.ElementaryAutomatonApplication;
import com.yz.cellularautomata.gameoflife.GameOfLifeApplication;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Launcher extends Application {

    @Override
    public void start(Stage stage) {
        Label title = new Label("Cellular Automata");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Button gameOfLifeButton = new Button("Game of Life");
        gameOfLifeButton.setPrefWidth(250);
        gameOfLifeButton.setPrefHeight(40);
        gameOfLifeButton.setOnAction(e -> {
            Stage appStage = new Stage();
            new GameOfLifeApplication().start(appStage);
        });

        Button elementaryButton = new Button("Elementary Cellular Automaton");
        elementaryButton.setPrefWidth(250);
        elementaryButton.setPrefHeight(40);
        elementaryButton.setOnAction(e -> {
            Stage appStage = new Stage();
            new ElementaryAutomatonApplication().start(appStage);
        });

        VBox root = new VBox(20, title, gameOfLifeButton, elementaryButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));

        Scene scene = new Scene(root, 350, 250);
        stage.setTitle("Cellular Automata Launcher");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
