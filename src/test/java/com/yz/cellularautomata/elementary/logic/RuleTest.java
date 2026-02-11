package com.yz.cellularautomata.elementary.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RuleTest {

    @Test
    void getRuleNumber() {
        Rule rule = new Rule(30);
        assertEquals(30, rule.ruleNumber());
    }

    @Test
    void invalidRuleNumberNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Rule(-1));
    }

    @Test
    void invalidRuleNumberTooHigh() {
        assertThrows(IllegalArgumentException.class, () -> new Rule(256));
    }

    @Test
    void boundaryRuleZero() {
        Rule rule = new Rule(0);
        assertEquals(0, rule.ruleNumber());
        // Rule 0: all inputs produce false
        assertFalse(rule.apply(false, false, false));
        assertFalse(rule.apply(false, false, true));
        assertFalse(rule.apply(true, true, true));
    }

    @Test
    void boundaryRule255() {
        Rule rule = new Rule(255);
        assertEquals(255, rule.ruleNumber());
        // Rule 255: all inputs produce true
        assertTrue(rule.apply(false, false, false));
        assertTrue(rule.apply(false, false, true));
        assertTrue(rule.apply(true, true, true));
    }

    @Test
    void rule30() {
        // Rule 30 binary: 00011110
        // index: 7=0, 6=0, 5=0, 4=1, 3=1, 2=1, 1=1, 0=0
        Rule rule = new Rule(30);

        // index 0 (000): false
        assertFalse(rule.apply(false, false, false));
        // index 1 (001): true
        assertTrue(rule.apply(false, false, true));
        // index 2 (010): true
        assertTrue(rule.apply(false, true, false));
        // index 3 (011): true
        assertTrue(rule.apply(false, true, true));
        // index 4 (100): true
        assertTrue(rule.apply(true, false, false));
        // index 5 (101): false
        assertFalse(rule.apply(true, false, true));
        // index 6 (110): false
        assertFalse(rule.apply(true, true, false));
        // index 7 (111): false
        assertFalse(rule.apply(true, true, true));
    }

    @Test
    void rule110() {
        // Rule 110 binary: 01101110
        // index: 7=0, 6=1, 5=1, 4=0, 3=1, 2=1, 1=1, 0=0
        Rule rule = new Rule(110);

        assertFalse(rule.apply(false, false, false)); // 0 -> 0
        assertTrue(rule.apply(false, false, true));   // 1 -> 1
        assertTrue(rule.apply(false, true, false));   // 2 -> 1
        assertTrue(rule.apply(false, true, true));    // 3 -> 1
        assertFalse(rule.apply(true, false, false));  // 4 -> 0
        assertTrue(rule.apply(true, false, true));    // 5 -> 1
        assertTrue(rule.apply(true, true, false));    // 6 -> 1
        assertFalse(rule.apply(true, true, true));    // 7 -> 0
    }

    @Test
    void rule90() {
        // Rule 90 binary: 01011010 (XOR rule)
        Rule rule = new Rule(90);

        assertFalse(rule.apply(false, false, false)); // 0 -> 0
        assertTrue(rule.apply(false, false, true));   // 1 -> 1
        assertFalse(rule.apply(false, true, false));  // 2 -> 0
        assertTrue(rule.apply(false, true, true));    // 3 -> 1
        assertTrue(rule.apply(true, false, false));   // 4 -> 1
        assertFalse(rule.apply(true, false, true));   // 5 -> 0
        assertTrue(rule.apply(true, true, false));    // 6 -> 1
        assertFalse(rule.apply(true, true, true));    // 7 -> 0
    }
}
