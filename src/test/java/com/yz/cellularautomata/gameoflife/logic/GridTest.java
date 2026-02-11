package com.yz.cellularautomata.gameoflife.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GridTest {

    @Test
    void constructorCreatesClearedGrid() {
        Grid grid = new Grid(5, 10);
        assertEquals(5, grid.getRows());
        assertEquals(10, grid.getCols());
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 10; c++) {
                assertEquals(CellState.DEAD, grid.getCell(r, c));
            }
        }
    }

    @Test
    void setCellAndGetCell() {
        Grid grid = new Grid(3, 3);
        grid.setCell(1, 2, CellState.ALIVE);
        assertEquals(CellState.ALIVE, grid.getCell(1, 2));
        assertEquals(CellState.DEAD, grid.getCell(0, 0));
    }

    @Test
    void toggleCell() {
        Grid grid = new Grid(3, 3);
        assertFalse(grid.isAlive(1, 1));

        grid.toggleCell(1, 1);
        assertTrue(grid.isAlive(1, 1));

        grid.toggleCell(1, 1);
        assertFalse(grid.isAlive(1, 1));
    }

    @Test
    void isAlive() {
        Grid grid = new Grid(3, 3);
        assertFalse(grid.isAlive(0, 0));
        grid.setCell(0, 0, CellState.ALIVE);
        assertTrue(grid.isAlive(0, 0));
    }

    @Test
    void countAliveNeighborsCenter() {
        // 3x3 grid, all alive except center
        Grid grid = new Grid(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                grid.setCell(r, c, CellState.ALIVE);
            }
        }
        grid.setCell(1, 1, CellState.DEAD);
        assertEquals(8, grid.countAliveNeighbors(1, 1));
    }

    @Test
    void countAliveNeighborsCorner() {
        Grid grid = new Grid(3, 3);
        grid.setCell(0, 1, CellState.ALIVE);
        grid.setCell(1, 0, CellState.ALIVE);
        grid.setCell(1, 1, CellState.ALIVE);
        // top-left corner has 3 neighbors alive
        assertEquals(3, grid.countAliveNeighbors(0, 0));
    }

    @Test
    void countAliveNeighborsEdge() {
        Grid grid = new Grid(3, 3);
        grid.setCell(0, 0, CellState.ALIVE);
        grid.setCell(0, 2, CellState.ALIVE);
        grid.setCell(1, 0, CellState.ALIVE);
        // top-center (0,1) has neighbors at (0,0), (0,2), (1,0), (1,1), (1,2)
        // only (0,0), (0,2), (1,0) are alive
        assertEquals(3, grid.countAliveNeighbors(0, 1));
    }

    @Test
    void countAliveNeighborsNoNeighbors() {
        Grid grid = new Grid(3, 3);
        grid.setCell(1, 1, CellState.ALIVE);
        // center is alive, but it should not count itself
        assertEquals(0, grid.countAliveNeighbors(1, 1));
    }

    @Test
    void clear() {
        Grid grid = new Grid(3, 3);
        grid.setCell(0, 0, CellState.ALIVE);
        grid.setCell(2, 2, CellState.ALIVE);
        grid.clear();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                assertEquals(CellState.DEAD, grid.getCell(r, c));
            }
        }
    }

    @Test
    void randomizeProducesMixedCells() {
        Grid grid = new Grid(20, 20);
        grid.randomize();
        boolean hasAlive = false;
        boolean hasDead = false;
        for (int r = 0; r < 20; r++) {
            for (int c = 0; c < 20; c++) {
                if (grid.isAlive(r, c)) hasAlive = true;
                else hasDead = true;
            }
        }
        // With 400 cells and 50% probability, both states should appear
        assertTrue(hasAlive, "Randomized grid should contain alive cells");
        assertTrue(hasDead, "Randomized grid should contain dead cells");
    }
}
