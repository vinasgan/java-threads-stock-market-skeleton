package org.threads.stockboard;

/**
 * Part 3, version C: both the writer and the readers are protected.
 */
class QuoteBoardC extends QuoteBoard {
    int bid = 0;
    int ask = SPREAD;
    // TODO: declare the fields bid (initial value 0) and ask (initial value SPREAD),
    //       both of type int.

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
        synchronized (this) {
            int snapshotBid = bid;
            int snapshotAsk = ask;
            return (ask - bid) == SPREAD;
        }
    }
}
