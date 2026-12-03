package org.threads.stockboard;

/**
 * Part 1: the "market open" flag, declared twice so both versions can be compared
 * in one program run.
 */
class FlagBoard {
    /** Version A (given): a plain field. */
    boolean flagA = true;

    /**
     * Version B.
     * TODO: change this declaration so that traders in mode B always notice
     *       that the market has closed.
     */
    volatile boolean flagB = true;

    /** Closes the market (given). */
    void close() {
        flagA = false;
        flagB = false;
    }
}
