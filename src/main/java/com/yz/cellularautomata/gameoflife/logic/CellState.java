package com.yz.cellularautomata.gameoflife.logic;

public enum CellState {
    ALIVE, DEAD;

    public boolean isAlive() {
        return this == ALIVE;
    }

    public CellState next(int aliveNeighbors) {
        if (this == ALIVE) {
            return (aliveNeighbors == 2 || aliveNeighbors == 3) ? ALIVE : DEAD;
        } else {
            return (aliveNeighbors == 3) ? ALIVE : DEAD;
        }
    }
}
