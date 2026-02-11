package com.yz.cellularautomata.elementary;

import com.yz.cellularautomata.elementary.logic.AutomatonSimulation;
import com.yz.cellularautomata.ui.CellularGrid;

import java.util.List;

public class ElementaryGrid extends CellularGrid {

    private AutomatonSimulation simulation;

    public ElementaryGrid(AutomatonSimulation simulation, double cellSize) {
        super(cellSize);
        this.simulation = simulation;
        draw();
    }

    public void setSimulation(AutomatonSimulation simulation) {
        this.simulation = simulation;
        draw();
    }

    @Override
    protected int getRows() {
        List<boolean[]> history = simulation.getHistory();
        return Math.max(history.size(), 1);
    }

    @Override
    protected int getCols() {
        return simulation.getWidth();
    }

    @Override
    protected boolean isCellAlive(int row, int col) {
        List<boolean[]> history = simulation.getHistory();
        if (row < history.size()) {
            return history.get(row)[col];
        }
        return false;
    }
}
