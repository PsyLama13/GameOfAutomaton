package com.yz.cellularautomata.elementary.logic;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AutomatonSimulationTest {

    @Test
    void initialStateHasSingleCenterCell() {
        AutomatonSimulation sim = new AutomatonSimulation(11, 30);
        assertEquals(0, sim.getGeneration());
        assertEquals(11, sim.getWidth());

        List<boolean[]> history = sim.getHistory();
        assertEquals(1, history.size());

        boolean[] row = history.getFirst();
        // only center cell (index 5) should be true
        for (int i = 0; i < 11; i++) {
            assertEquals(i == 5, row[i], "Cell " + i);
        }
    }

    @Test
    void stepIncrementsGeneration() {
        AutomatonSimulation sim = new AutomatonSimulation(11, 30);
        sim.step();
        assertEquals(1, sim.getGeneration());
        assertEquals(2, sim.getHistory().size());
        sim.step();
        assertEquals(2, sim.getGeneration());
        assertEquals(3, sim.getHistory().size());
    }

    @Test
    void resetRestoresToInitialState() {
        AutomatonSimulation sim = new AutomatonSimulation(11, 30);
        sim.step();
        sim.step();
        sim.step();
        sim.reset();

        assertEquals(0, sim.getGeneration());
        assertEquals(1, sim.getHistory().size());
        boolean[] row = sim.getHistory().getFirst();
        for (int i = 0; i < 11; i++) {
            assertEquals(i == 5, row[i]);
        }
    }

    @Test
    void setRuleChangesRule() {
        AutomatonSimulation sim = new AutomatonSimulation(11, 30);
        assertEquals(30, sim.getRule().ruleNumber());
        sim.setRule(110);
        assertEquals(110, sim.getRule().ruleNumber());
    }

    @Test
    void randomizeProducesMixedInitialState() {
        AutomatonSimulation sim = new AutomatonSimulation(100, 30);
        sim.randomize();

        assertEquals(0, sim.getGeneration());
        assertEquals(1, sim.getHistory().size());

        boolean[] row = sim.getHistory().getFirst();
        boolean hasTrue = false;
        boolean hasFalse = false;
        for (boolean cell : row) {
            if (cell) hasTrue = true;
            else hasFalse = true;
        }
        assertTrue(hasTrue, "Randomized row should contain true cells");
        assertTrue(hasFalse, "Randomized row should contain false cells");
    }

    @Test
    void rule30FirstStepFromSingleCenter() {
        // Width 7, center at index 3: ...X...
        // Rule 30: left XOR (center OR right)
        // Step 1: ..XXX..
        //   pos 0: apply(F,F,F)=F
        //   pos 1: apply(F,F,F)=F
        //   pos 2: apply(F,F,T)=T   (right of center)
        //   pos 3: apply(F,T,F)=T   (center)
        //   pos 4: apply(T,F,F)=T   (left of center)
        //   pos 5: apply(F,F,F)=F
        //   pos 6: apply(F,F,F)=F
        AutomatonSimulation sim = new AutomatonSimulation(7, 30);
        sim.step();

        boolean[] gen1 = sim.getHistory().get(1);
        assertFalse(gen1[0]);
        assertFalse(gen1[1]);
        assertTrue(gen1[2]);
        assertTrue(gen1[3]);
        assertTrue(gen1[4]);
        assertFalse(gen1[5]);
        assertFalse(gen1[6]);
    }

    @Test
    void rule30SecondStep() {
        // After step 1: ..XXX..
        // Step 2:
        //   pos 0: apply(F,F,F)=F
        //   pos 1: apply(F,F,T)=T
        //   pos 2: apply(F,T,T)=T
        //   pos 3: apply(T,T,T)=F
        //   pos 4: apply(T,T,F)=F
        //   pos 5: apply(T,F,F)=T
        //   pos 6: apply(F,F,F)=F
        AutomatonSimulation sim = new AutomatonSimulation(7, 30);
        sim.step();
        sim.step();

        boolean[] gen2 = sim.getHistory().get(2);
        assertFalse(gen2[0]);
        assertTrue(gen2[1]);
        assertTrue(gen2[2]);
        assertFalse(gen2[3]);
        assertFalse(gen2[4]);
        assertTrue(gen2[5]);
        assertFalse(gen2[6]);
    }

    @Test
    void historyPreservesAllGenerations() {
        AutomatonSimulation sim = new AutomatonSimulation(11, 30);
        sim.step();
        sim.step();
        sim.step();

        List<boolean[]> history = sim.getHistory();
        assertEquals(4, history.size());
        // initial state should still be intact
        boolean[] gen0 = history.getFirst();
        assertTrue(gen0[5]);
    }

    @Test
    void boundaryConditionsLeftEdge() {
        // left boundary cell has no left neighbor (treated as false)
        AutomatonSimulation sim = new AutomatonSimulation(3, 30);
        // initial: .X. (center at index 1)
        sim.step();
        boolean[] gen1 = sim.getHistory().get(1);
        // pos 0: apply(F,F,T) = T (rule 30, index 1)
        assertTrue(gen1[0]);
    }

    @Test
    void boundaryConditionsRightEdge() {
        AutomatonSimulation sim = new AutomatonSimulation(3, 30);
        // initial: .X. (center at index 1)
        sim.step();
        boolean[] gen1 = sim.getHistory().get(1);
        // pos 2: apply(T,F,F) = T (rule 30, index 4)
        assertTrue(gen1[2]);
    }
}
