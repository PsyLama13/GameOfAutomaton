package com.yz.cellularautomata.gameoflife.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimulationTest {

    @Test
    void initialState() {
        Simulation sim = new Simulation(5, 5);
        assertEquals(0, sim.getGeneration());
        assertNotNull(sim.getGrid());
    }

    @Test
    void stepIncrementsGeneration() {
        Simulation sim = new Simulation(5, 5);
        sim.step();
        assertEquals(1, sim.getGeneration());
        sim.step();
        assertEquals(2, sim.getGeneration());
    }

    @Test
    void resetClearsGridAndGeneration() {
        Simulation sim = new Simulation(5, 5);
        sim.getGrid().setCell(2, 2, CellState.ALIVE);
        sim.step();
        sim.step();
        sim.reset();
        assertEquals(0, sim.getGeneration());
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                assertFalse(sim.getGrid().isAlive(r, c));
            }
        }
    }

    @Test
    void emptyGridStaysEmpty() {
        Simulation sim = new Simulation(5, 5);
        sim.step();
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                assertFalse(sim.getGrid().isAlive(r, c));
            }
        }
    }

    @Test
    void blockStillLife() {
        // 2x2 block is a still life - should not change
        Simulation sim = new Simulation(4, 4);
        sim.getGrid().setCell(1, 1, CellState.ALIVE);
        sim.getGrid().setCell(1, 2, CellState.ALIVE);
        sim.getGrid().setCell(2, 1, CellState.ALIVE);
        sim.getGrid().setCell(2, 2, CellState.ALIVE);

        sim.step();

        assertTrue(sim.getGrid().isAlive(1, 1));
        assertTrue(sim.getGrid().isAlive(1, 2));
        assertTrue(sim.getGrid().isAlive(2, 1));
        assertTrue(sim.getGrid().isAlive(2, 2));
        // corners should remain dead
        assertFalse(sim.getGrid().isAlive(0, 0));
        assertFalse(sim.getGrid().isAlive(3, 3));
    }

    @Test
    void blinkerOscillator() {
        // Horizontal blinker should become vertical after one step
        //  .X.       ...
        //  .X.  -->  XXX
        //  .X.       ...
        Simulation sim = new Simulation(5, 5);
        sim.getGrid().setCell(1, 2, CellState.ALIVE);
        sim.getGrid().setCell(2, 2, CellState.ALIVE);
        sim.getGrid().setCell(3, 2, CellState.ALIVE);

        sim.step();

        // Should now be horizontal
        assertFalse(sim.getGrid().isAlive(1, 2));
        assertFalse(sim.getGrid().isAlive(3, 2));
        assertTrue(sim.getGrid().isAlive(2, 1));
        assertTrue(sim.getGrid().isAlive(2, 2));
        assertTrue(sim.getGrid().isAlive(2, 3));

        sim.step();

        // Should return to vertical
        assertTrue(sim.getGrid().isAlive(1, 2));
        assertTrue(sim.getGrid().isAlive(2, 2));
        assertTrue(sim.getGrid().isAlive(3, 2));
        assertFalse(sim.getGrid().isAlive(2, 1));
        assertFalse(sim.getGrid().isAlive(2, 3));
    }

    @Test
    void singleCellDies() {
        Simulation sim = new Simulation(5, 5);
        sim.getGrid().setCell(2, 2, CellState.ALIVE);
        sim.step();
        assertFalse(sim.getGrid().isAlive(2, 2));
    }
}
