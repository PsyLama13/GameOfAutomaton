package com.yz.cellularautomata.gameoflife;

import com.yz.cellularautomata.gameoflife.logic.Simulation;
import com.yz.cellularautomata.ui.CellularAutomatonApplication;
import com.yz.cellularautomata.ui.CellularGrid;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.HBox;
import javafx.util.Duration;

public class GameOfLifeApplication extends CellularAutomatonApplication {

    private Simulation simulation;
    private GameGrid gameGrid;
    private Timeline timeline;

    @Override
    protected CellularGrid createInitialGrid() {
        simulation = new Simulation(100, 100);
        gameGrid = new GameGrid(simulation.getGrid(), 20);

        timeline = new Timeline(new KeyFrame(Duration.millis(200), e -> {
            simulation.step();
            gameGrid.setGrid(simulation.getGrid());
            updateGenerationLabel(simulation.getGeneration());
        }));
        timeline.setCycleCount(Animation.INDEFINITE);

        return gameGrid;
    }

    @Override
    protected HBox createControls() {
        Button startButton = new Button("Start");
        Button pauseButton = new Button("Pause");
        Button stopButton = new Button("Stop");
        Button randomButton = new Button("Random");

        startButton.setOnAction(e -> timeline.play());
        pauseButton.setOnAction(e -> timeline.pause());
        stopButton.setOnAction(e -> {
            timeline.stop();
            simulation.reset();
            gameGrid.setGrid(simulation.getGrid());
            resetGenerationLabel();
        });
        randomButton.setOnAction(e -> {
            simulation.getGrid().randomize();
            gameGrid.draw();
        });

        return new HBox(10, startButton, pauseButton, stopButton, randomButton, generationLabel);
    }

    @Override
    protected HBox createSettings() {
        Spinner<Integer> rowsSpinner = new Spinner<>(10, 1000, 100, 10);
        Spinner<Integer> colsSpinner = new Spinner<>(10, 1000, 100, 10);
        Spinner<Integer> cellSizeSpinner = new Spinner<>(2, 50, 20, 1);
        rowsSpinner.setEditable(true);
        colsSpinner.setEditable(true);
        cellSizeSpinner.setEditable(true);
        rowsSpinner.setPrefWidth(80);
        colsSpinner.setPrefWidth(80);
        cellSizeSpinner.setPrefWidth(80);

        Button applyButton = new Button("Apply");
        applyButton.setOnAction(e -> {
            timeline.stop();
            int rows = rowsSpinner.getValue();
            int cols = colsSpinner.getValue();
            int cellSize = cellSizeSpinner.getValue();
            simulation = new Simulation(rows, cols);
            gameGrid = new GameGrid(simulation.getGrid(), cellSize);
            scrollPane.setContent(gameGrid);
            resetGenerationLabel();
        });

        return new HBox(10,
                new Label("Rows:"), rowsSpinner,
                new Label("Cols:"), colsSpinner,
                new Label("Cell Size:"), cellSizeSpinner,
                applyButton);
    }

    @Override
    protected String getTitle() {
        return "Game of Life";
    }

    @Override
    protected int getWindowWidth() {
        return 800;
    }

    @Override
    protected int getWindowHeight() {
        return 600;
    }
}
