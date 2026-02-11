package com.yz.cellularautomata.ui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class CellularGrid extends Canvas {

    protected final double cellSize;

    protected CellularGrid(double cellSize) {
        this.cellSize = cellSize;
    }

    protected abstract int getRows();

    protected abstract int getCols();

    protected abstract boolean isCellAlive(int row, int col);

    protected void updateCanvasSize() {
        setWidth(getCols() * cellSize + 1);
        setHeight(getRows() * cellSize + 1);
    }

    public void draw() {
        updateCanvasSize();
        GraphicsContext gc = getGraphicsContext2D();
        double width = getWidth();
        double height = getHeight();

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, width, height);

        gc.setFill(Color.BLACK);
        int rows = getRows();
        int cols = getCols();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (isCellAlive(r, c)) {
                    gc.fillRect(c * cellSize, r * cellSize, cellSize, cellSize);
                }
            }
        }

        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(1);
        for (int r = 0; r <= rows; r++) {
            double y = r * cellSize + 0.5;
            gc.strokeLine(0, y, cols * cellSize, y);
        }
        for (int c = 0; c <= cols; c++) {
            double x = c * cellSize + 0.5;
            gc.strokeLine(x, 0, x, rows * cellSize);
        }
    }
}
