package com.yz.cellularautomata.gameoflife.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CellStateTest {

    @Test
    void isAlive() {
        assertTrue(CellState.ALIVE.isAlive());
        assertFalse(CellState.DEAD.isAlive());
    }

    // --- Living cell rules ---

    @Test
    void livingCellWithNoNeighborsDies() {
        assertEquals(CellState.DEAD, CellState.ALIVE.next(0));
    }

    @Test
    void livingCellWithOneNeighborDies() {
        assertEquals(CellState.DEAD, CellState.ALIVE.next(1));
    }

    @Test
    void livingCellWithTwoNeighborsSurvives() {
        assertEquals(CellState.ALIVE, CellState.ALIVE.next(2));
    }

    @Test
    void livingCellWithThreeNeighborsSurvives() {
        assertEquals(CellState.ALIVE, CellState.ALIVE.next(3));
    }

    @Test
    void livingCellWithFourNeighborsDies() {
        assertEquals(CellState.DEAD, CellState.ALIVE.next(4));
    }

    @Test
    void livingCellWithEightNeighborsDies() {
        assertEquals(CellState.DEAD, CellState.ALIVE.next(8));
    }

    // --- Dead cell rules ---

    @Test
    void deadCellWithNoNeighborsStaysDead() {
        assertEquals(CellState.DEAD, CellState.DEAD.next(0));
    }

    @Test
    void deadCellWithTwoNeighborsStaysDead() {
        assertEquals(CellState.DEAD, CellState.DEAD.next(2));
    }

    @Test
    void deadCellWithThreeNeighborsBecomesAlive() {
        assertEquals(CellState.ALIVE, CellState.DEAD.next(3));
    }

    @Test
    void deadCellWithFourNeighborsStaysDead() {
        assertEquals(CellState.DEAD, CellState.DEAD.next(4));
    }
}
