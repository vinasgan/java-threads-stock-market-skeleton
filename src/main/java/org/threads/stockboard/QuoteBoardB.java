package org.threads.stockboard;

/**
 * Part 3, version B: the writer is protected, the readers are NOT.
 */
class QuoteBoardB extends QuoteBoard {
    // TODO: declare the fields bid (initial value 0) and ask (initial value SPREAD),
    //       both of type int.
    int bid = 0;
    int ask = SPREAD;

    @Override
    void publish(int p) {
        // TODO: bid = p;  then  ask = p + SPREAD;  (two separate assignments)
        //       Apply the protection described in the class comment.
        synchronized (this) {
            bid = p;
            ask = p + SPREAD;
        }
    }

    @Override
    boolean snapshotConsistent() {
        // TODO: read bid into a local variable, then read ask into another one,
        //       and return (ask - bid) == SPREAD.
        //       Apply the protection described in the class comment.
        int snapshotBid = bid;
        int snapshotAsk = ask;
        return (ask - bid) == SPREAD;
    }
}
