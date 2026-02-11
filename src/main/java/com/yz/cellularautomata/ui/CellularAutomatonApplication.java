package com.yz.cellularautomata.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public abstract class CellularAutomatonApplication extends Application {

    protected ScrollPane scrollPane;
    protected Label generationLabel;

    @Override
    public void start(Stage stage) {
        generationLabel = new Label("Generation: 0");

        HBox controls = createControls();
        controls.setPadding(new Insets(10, 10, 0, 10));

        HBox settings = createSettings();
        settings.setPadding(new Insets(10));

        VBox toolbar = new VBox(settings, controls);

        scrollPane = new ScrollPane(createInitialGrid());
        scrollPane.setPannable(true);

        BorderPane root = new BorderPane();
        root.setTop(toolbar);
        root.setCenter(scrollPane);

        Scene scene = new Scene(root, getWindowWidth(), getWindowHeight());
        stage.setTitle(getTitle());
        stage.setScene(scene);
        stage.show();
    }

    protected abstract HBox createControls();

    protected abstract HBox createSettings();

    protected abstract CellularGrid createInitialGrid();

    protected abstract String getTitle();

    protected abstract int getWindowWidth();

    protected abstract int getWindowHeight();

    protected void updateGenerationLabel(int generation) {
        generationLabel.setText("Generation: " + generation);
    }

    protected void resetGenerationLabel() {
        generationLabel.setText("Generation: 0");
    }
}
