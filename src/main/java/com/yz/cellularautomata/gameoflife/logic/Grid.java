package com.yz.cellularautomata.gameoflife.logic;

import java.util.Random;

public class Grid {
    private final int rows;
    private final int cols;
    private final CellState[][] cells;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new CellState[rows][cols];
        clear();
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public CellState getCell(int row, int col) {
        return cells[row][col];
    }

    public void setCell(int row, int col, CellState state) {
        cells[row][col] = state;
    }

    public void toggleCell(int row, int col) {
        cells[row][col] = cells[row][col].isAlive() ? CellState.DEAD : CellState.ALIVE;
    }

    public boolean isAlive(int row, int col) {
        return cells[row][col].isAlive();
    }

    public int countAliveNeighbors(int row, int col) {
        int count = 0;
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = col - 1; c <= col + 1; c++) {
                if (r == row && c == col) continue;
                if (r >= 0 && r < rows && c >= 0 && c < cols && cells[r][c].isAlive()) {
                    count++;
                }
            }
        }
        return count;
    }

    public Grid nextGeneration() {
        Grid next = new Grid(rows, cols);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int neighbors = countAliveNeighbors(r, c);
                next.setCell(r, c, cells[r][c].next(neighbors));
            }
        }
        return next;
    }

    public void clear() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = CellState.DEAD;
            }
        }
    }

    public void randomize() {
        Random random = new Random();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = random.nextBoolean() ? CellState.ALIVE : CellState.DEAD;
            }
        }
    }
}
