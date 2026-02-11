package com.yz.cellularautomata.gameoflife.logic;

import org.approvaltests.Approvals;
import org.junit.jupiter.api.Test;

class GameOfLifeApprovalTest {

    private String gridToString(Grid grid) {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < grid.getRows(); r++) {
            for (int c = 0; c < grid.getCols(); c++) {
                sb.append(grid.isAlive(r, c) ? 'X' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private String runSimulation(Simulation sim, int generations) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Generation 0 ===\n");
        sb.append(gridToString(sim.getGrid()));
        for (int i = 1; i <= generations; i++) {
            sim.step();
            sb.append("\n=== Generation ").append(i).append(" ===\n");
            sb.append(gridToString(sim.getGrid()));
        }
        return sb.toString();
    }

    // --- Still lifes ---

    @Test
    void blockStillLife() {
        Simulation sim = new Simulation(6, 6);
        sim.getGrid().setCell(2, 2, CellState.ALIVE);
        sim.getGrid().setCell(2, 3, CellState.ALIVE);
        sim.getGrid().setCell(3, 2, CellState.ALIVE);
        sim.getGrid().setCell(3, 3, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 3));
    }

    @Test
    void beehiveStillLife() {
        Simulation sim = new Simulation(7, 7);
        sim.getGrid().setCell(2, 3, CellState.ALIVE);
        sim.getGrid().setCell(3, 2, CellState.ALIVE);
        sim.getGrid().setCell(3, 4, CellState.ALIVE);
        sim.getGrid().setCell(4, 3, CellState.ALIVE);
        sim.getGrid().setCell(2, 4, CellState.ALIVE);
        sim.getGrid().setCell(4, 2, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 3));
    }

    @Test
    void loafStillLife() {
        Simulation sim = new Simulation(8, 8);
        sim.getGrid().setCell(2, 3, CellState.ALIVE);
        sim.getGrid().setCell(2, 4, CellState.ALIVE);
        sim.getGrid().setCell(3, 2, CellState.ALIVE);
        sim.getGrid().setCell(3, 5, CellState.ALIVE);
        sim.getGrid().setCell(4, 3, CellState.ALIVE);
        sim.getGrid().setCell(4, 5, CellState.ALIVE);
        sim.getGrid().setCell(5, 4, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 3));
    }

    // --- Oscillators ---

    @Test
    void blinkerOscillator() {
        Simulation sim = new Simulation(7, 7);
        sim.getGrid().setCell(3, 2, CellState.ALIVE);
        sim.getGrid().setCell(3, 3, CellState.ALIVE);
        sim.getGrid().setCell(3, 4, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 6));
    }

    @Test
    void toadOscillator() {
        Simulation sim = new Simulation(8, 8);
        sim.getGrid().setCell(3, 2, CellState.ALIVE);
        sim.getGrid().setCell(3, 3, CellState.ALIVE);
        sim.getGrid().setCell(3, 4, CellState.ALIVE);
        sim.getGrid().setCell(4, 3, CellState.ALIVE);
        sim.getGrid().setCell(4, 4, CellState.ALIVE);
        sim.getGrid().setCell(4, 5, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 6));
    }

    @Test
    void beaconOscillator() {
        Simulation sim = new Simulation(8, 8);
        sim.getGrid().setCell(2, 2, CellState.ALIVE);
        sim.getGrid().setCell(2, 3, CellState.ALIVE);
        sim.getGrid().setCell(3, 2, CellState.ALIVE);
        sim.getGrid().setCell(3, 3, CellState.ALIVE);
        sim.getGrid().setCell(4, 4, CellState.ALIVE);
        sim.getGrid().setCell(4, 5, CellState.ALIVE);
        sim.getGrid().setCell(5, 4, CellState.ALIVE);
        sim.getGrid().setCell(5, 5, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 6));
    }

    // --- Spaceships ---

    @Test
    void gliderMovement() {
        Simulation sim = new Simulation(12, 12);
        sim.getGrid().setCell(1, 2, CellState.ALIVE);
        sim.getGrid().setCell(2, 3, CellState.ALIVE);
        sim.getGrid().setCell(3, 1, CellState.ALIVE);
        sim.getGrid().setCell(3, 2, CellState.ALIVE);
        sim.getGrid().setCell(3, 3, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 20));
    }

    @Test
    void lightweightSpaceship() {
        Simulation sim = new Simulation(10, 20);
        sim.getGrid().setCell(2, 2, CellState.ALIVE);
        sim.getGrid().setCell(2, 5, CellState.ALIVE);
        sim.getGrid().setCell(3, 1, CellState.ALIVE);
        sim.getGrid().setCell(4, 1, CellState.ALIVE);
        sim.getGrid().setCell(4, 5, CellState.ALIVE);
        sim.getGrid().setCell(5, 1, CellState.ALIVE);
        sim.getGrid().setCell(5, 2, CellState.ALIVE);
        sim.getGrid().setCell(5, 3, CellState.ALIVE);
        sim.getGrid().setCell(5, 4, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 16));
    }

    // --- Methuselahs ---

    @Test
    void rPentominoFirst20Generations() {
        Simulation sim = new Simulation(25, 25);
        sim.getGrid().setCell(11, 12, CellState.ALIVE);
        sim.getGrid().setCell(11, 13, CellState.ALIVE);
        sim.getGrid().setCell(12, 11, CellState.ALIVE);
        sim.getGrid().setCell(12, 12, CellState.ALIVE);
        sim.getGrid().setCell(13, 12, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 20));
    }

    // --- Edge cases ---

    @Test
    void singleCellDies() {
        Simulation sim = new Simulation(5, 5);
        sim.getGrid().setCell(2, 2, CellState.ALIVE);
        Approvals.verify(runSimulation(sim, 2));
    }

    @Test
    void emptyGridStaysEmpty() {
        Simulation sim = new Simulation(5, 5);
        Approvals.verify(runSimulation(sim, 3));
    }

    @Test
    void fullGridEvolution() {
        Simulation sim = new Simulation(6, 6);
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 6; c++) {
                sim.getGrid().setCell(r, c, CellState.ALIVE);
            }
        }
        Approvals.verify(runSimulation(sim, 5));
    }
}
