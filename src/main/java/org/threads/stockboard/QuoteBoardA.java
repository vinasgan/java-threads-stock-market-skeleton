package org.threads.stockboard;

/**
 * Part 3, version A: all fields are protected individually (the same way as in Part 1 version B); nothing else is protected.
 */
class QuoteBoardA extends QuoteBoard {
    // TODO: declare the fields bid (initial value 0) and ask (initial value SPREAD),
    //       both of type int.

    @Override
    void publish(int p) {
        // TODO: bid = p;  then  ask = p + SPREAD;  (two separate assignments)
        //       Apply the protection described in the class comment.
    }

    @Override
    boolean snapshotConsistent() {
        // TODO: read bid into a local variable, then read ask into another one,
        //       and return (ask - bid) == SPREAD.
        //       Apply the protection described in the class comment.
        return true; // placeholder: replace
    }
}
