package com.yz.cellularautomata.gameoflife.logic;

public class Simulation {

    private final int rows;
    private final int cols;
    private Grid grid;
    private int generation;

    public Simulation(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new Grid(rows, cols);
        this.generation = 0;
    }

    public void step() {
        grid = grid.nextGeneration();
        generation++;
    }

    public Grid getGrid() {
        return grid;
    }

    public int getGeneration() {
        return generation;
    }

    public void reset() {
        grid = new Grid(rows, cols);
        generation = 0;
    }
}
