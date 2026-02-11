package com.yz.cellularautomata.elementary.logic;

import org.approvaltests.Approvals;
import org.junit.jupiter.api.Test;

import java.util.List;

class ElementaryAutomatonApprovalTest {

    private String historyToString(AutomatonSimulation sim) {
        StringBuilder sb = new StringBuilder();
        sb.append("Rule: ").append(sim.getRule().ruleNumber());
        sb.append(", Width: ").append(sim.getWidth()).append('\n');
        sb.append('\n');
        List<boolean[]> history = sim.getHistory();
        for (int r = 0; r < history.size(); r++) {
            sb.append(String.format("Gen %3d: ", r));
            boolean[] row = history.get(r);
            for (boolean cell : row) {
                sb.append(cell ? 'X' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private String runFromSingleCenter(int ruleNumber, int width, int generations) {
        AutomatonSimulation sim = new AutomatonSimulation(width, ruleNumber);
        for (int i = 0; i < generations; i++) {
            sim.step();
        }
        return historyToString(sim);
    }

    // --- Classic rules from single center cell ---

    @Test
    void rule30SingleCenter() {
        Approvals.verify(runFromSingleCenter(30, 41, 20));
    }

    @Test
    void rule90SierpinskiTriangle() {
        Approvals.verify(runFromSingleCenter(90, 41, 20));
    }

    @Test
    void rule110TuringComplete() {
        Approvals.verify(runFromSingleCenter(110, 41, 20));
    }

    @Test
    void rule184TrafficFlow() {
        Approvals.verify(runFromSingleCenter(184, 41, 20));
    }

    @Test
    void rule0AllDie() {
        Approvals.verify(runFromSingleCenter(0, 21, 10));
    }

    @Test
    void rule255AllAlive() {
        Approvals.verify(runFromSingleCenter(255, 21, 10));
    }

    @Test
    void rule150() {
        Approvals.verify(runFromSingleCenter(150, 41, 20));
    }

    @Test
    void rule182() {
        Approvals.verify(runFromSingleCenter(182, 41, 20));
    }

    // --- Edge cases ---

    @Test
    void narrowWidth3() {
        Approvals.verify(runFromSingleCenter(30, 3, 10));
    }

    @Test
    void narrowWidth5Rule110() {
        Approvals.verify(runFromSingleCenter(110, 5, 15));
    }

    // --- Custom initial states ---

    @Test
    void rule30WithAlternatingInitialState() {
        AutomatonSimulation sim = new AutomatonSimulation(21, 30);
        sim.getHistory().clear();
        boolean[] initial = new boolean[21];
        for (int i = 0; i < 21; i++) {
            initial[i] = (i % 2 == 0);
        }
        sim.getHistory().add(initial);
        for (int i = 0; i < 15; i++) {
            sim.step();
        }
        Approvals.verify(historyToString(sim));
    }

    @Test
    void rule90WithBlockInitialState() {
        AutomatonSimulation sim = new AutomatonSimulation(21, 90);
        sim.getHistory().clear();
        boolean[] initial = new boolean[21];
        for (int i = 8; i <= 12; i++) {
            initial[i] = true;
        }
        sim.getHistory().add(initial);
        for (int i = 0; i < 15; i++) {
            sim.step();
        }
        Approvals.verify(historyToString(sim));
    }

    @Test
    void rule110WithTwoCellsInitialState() {
        AutomatonSimulation sim = new AutomatonSimulation(31, 110);
        sim.getHistory().clear();
        boolean[] initial = new boolean[31];
        initial[10] = true;
        initial[20] = true;
        sim.getHistory().add(initial);
        for (int i = 0; i < 20; i++) {
            sim.step();
        }
        Approvals.verify(historyToString(sim));
    }
}
