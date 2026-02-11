package com.yz.cellularautomata.elementary.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AutomatonSimulation {

    private final int width;
    private Rule rule;
    private final List<boolean[]> history;
    private boolean background;
    Random random = new Random();

    public AutomatonSimulation(int width, int ruleNumber) {
        this.width = width;
        this.rule = new Rule(ruleNumber);
        this.history = new ArrayList<>();
        this.background = false;
        initSingleCenter();
    }

    private void initSingleCenter() {
        boolean[] initial = new boolean[width];
        initial[width / 2] = true;
        history.add(initial);
    }

    public void step() {
        boolean[] current = history.getLast();
        boolean[] next = new boolean[width];
        for (int i = 0; i < width; i++) {
            boolean left = i > 0 ? current[i - 1] : background;
            boolean center = current[i];
            boolean right = i < width - 1 ? current[i + 1] : background;
            next[i] = rule.apply(left, center, right);
        }
        background = rule.apply(background, background, background);
        history.add(next);
    }

    public void setRule(int ruleNumber) {
        this.rule = new Rule(ruleNumber);
    }

    public Rule getRule() {
        return rule;
    }

    public List<boolean[]> getHistory() {
        return history;
    }

    public int getGeneration() {
        return history.size() - 1;
    }

    public int getWidth() {
        return width;
    }

    public int getMaxGenerations() {
        return width / 2;
    }

    public boolean isFinished() {
        return getGeneration() >= getMaxGenerations();
    }

    public void runToCompletion() {
        while (!isFinished()) {
            step();
        }
    }

    public void reset() {
        history.clear();
        background = false;
        initSingleCenter();
    }

    public void randomize() {
        history.clear();
        background = false;
        boolean[] initial = new boolean[width];

        for (int i = 0; i < width; i++) {
            initial[i] = random.nextBoolean();
        }
        history.add(initial);
    }
}