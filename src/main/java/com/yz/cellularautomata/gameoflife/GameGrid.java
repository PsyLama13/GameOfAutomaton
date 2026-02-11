package com.yz.cellularautomata.gameoflife;

import com.yz.cellularautomata.gameoflife.logic.Grid;
import com.yz.cellularautomata.ui.CellularGrid;
import javafx.scene.input.MouseEvent;

public class GameGrid extends CellularGrid {

    private Grid grid;

    public GameGrid(Grid grid, double cellSize) {
        super(cellSize);
        this.grid = grid;
        updateCanvasSize();
        setOnMouseClicked(this::onMouseClicked);
        draw();
    }

    private void onMouseClicked(MouseEvent event) {
        int col = (int) (event.getX() / cellSize);
        int row = (int) (event.getY() / cellSize);
        if (row >= 0 && row < grid.getRows() && col >= 0 && col < grid.getCols()) {
            grid.toggleCell(row, col);
            draw();
        }
    }

    public void setGrid(Grid grid) {
        this.grid = grid;
        draw();
    }

    @Override
    protected int getRows() {
        return grid.getRows();
    }

    @Override
    protected int getCols() {
        return grid.getCols();
    }

    @Override
    protected boolean isCellAlive(int row, int col) {
        return grid.isAlive(row, col);
    }
}
