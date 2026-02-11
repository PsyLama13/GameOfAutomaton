package com.yz.cellularautomata.elementary.logic;

/**
 * Represents one of the 256 elementary cellular automaton rules (Wolfram rules).
 * <p>
 * Each rule defines the next state of a cell based on its 3-cell neighborhood:
 * the cell itself and its left and right neighbors.
 * <p>
 * There are 8 possible neighborhood patterns (2^3), and each can produce
 * either alive or dead. This gives 2^8 = 256 possible rules.
 * <p>
 * The rule number encodes all 8 outcomes as a single byte.
 * Example - Rule 30 (binary: 00011110):
 * <p>
 * Neighborhood:  XXX  XX.  X.X  X..  .XX  .X.  ..X  ...
 * Index:          7    6    5    4    3    2    1    0
 * Rule 30 bit:    0    0    0    1    1    1    1    0
 * Result:        dead dead dead alive alive alive alive dead
 */
public record Rule(int ruleNumber) {

    public Rule {
        if (ruleNumber < 0 || ruleNumber > 255) {
            throw new IllegalArgumentException("Rule number must be between 0 and 255");
        }
    }

    public boolean apply(boolean left, boolean center, boolean right) {
        // The three neighbors form a 3-bit number (left=MSB, right=LSB)
        // which directly indexes into the outcomes table.
        // Example: left=true, center=false, right=true → binary 101 → index 5
        int index = (left ? 4 : 0) | (center ? 2 : 0) | (right ? 1 : 0);
        return ((ruleNumber >> index) & 1) == 1;
    }
}
