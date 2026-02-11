package com.yz.cellularautomata.elementary;

import com.yz.cellularautomata.elementary.logic.AutomatonSimulation;
import com.yz.cellularautomata.ui.CellularAutomatonApplication;
import com.yz.cellularautomata.ui.CellularGrid;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.HBox;

public class ElementaryAutomatonApplication extends CellularAutomatonApplication {

    private AutomatonSimulation simulation;
    private ElementaryGrid elementaryGrid;

    @Override
    protected CellularGrid createInitialGrid() {
        simulation = new AutomatonSimulation(201, 30);
        elementaryGrid = new ElementaryGrid(simulation, 4);
        return elementaryGrid;
    }

    @Override
    protected HBox createControls() {
        Button startButton = new Button("Start");
        Button stopButton = new Button("Stop");
        Button randomButton = new Button("Random");

        startButton.setOnAction(e -> {
            simulation.runToCompletion();
            elementaryGrid.draw();
            updateGenerationLabel(simulation.getGeneration());
        });
        stopButton.setOnAction(e -> {
            simulation.reset();
            elementaryGrid.draw();
            resetGenerationLabel();
        });
        randomButton.setOnAction(e -> {
            simulation.randomize();
            elementaryGrid.draw();
            resetGenerationLabel();
        });

        return new HBox(10, startButton, stopButton, randomButton, generationLabel);
    }

    @Override
    protected HBox createSettings() {
        Spinner<Integer> ruleSpinner = new Spinner<>(0, 255, 30, 1);
        ruleSpinner.setEditable(true);
        ruleSpinner.setPrefWidth(80);

        Spinner<Integer> widthSpinner = new Spinner<>(10, 9999, 201, 10);
        Spinner<Integer> cellSizeSpinner = new Spinner<>(1, 50, 4, 1);
        widthSpinner.setEditable(true);
        cellSizeSpinner.setEditable(true);
        widthSpinner.setPrefWidth(80);
        cellSizeSpinner.setPrefWidth(80);

        Button applyButton = new Button("Apply");
        applyButton.setOnAction(e -> {
            int width = widthSpinner.getValue();
            int ruleNumber = ruleSpinner.getValue();
            int cellSize = cellSizeSpinner.getValue();
            simulation = new AutomatonSimulation(width, ruleNumber);
            elementaryGrid = new ElementaryGrid(simulation, cellSize);
            scrollPane.setContent(elementaryGrid);
            resetGenerationLabel();
        });

        ruleSpinner.valueProperty().addListener((obs, oldVal, newVal) -> simulation.setRule(newVal));

        return new HBox(10,
                new Label("Rule:"), ruleSpinner,
                new Label("Width:"), widthSpinner,
                new Label("Cell Size:"), cellSizeSpinner,
                applyButton);
    }

    @Override
    protected String getTitle() {
        return "Elementary Cellular Automaton";
    }

    @Override
    protected int getWindowWidth() {
        return 900;
    }

    @Override
    protected int getWindowHeight() {
        return 600;
    }
}
