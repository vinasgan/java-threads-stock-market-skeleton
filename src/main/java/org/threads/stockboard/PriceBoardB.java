package org.threads.stockboard;

/**
 * Part 2, version B: the price is updated correctly, no update is ever lost.
 */
class PriceBoardB extends PriceBoard {
    int price = 0;
    // TODO: declare the field that holds the price (type int, initial value 0).

    private final boolean widenWindow;

    /** @param widenWindow if true, yield between the read and the write (given) */
    PriceBoardB(boolean widenWindow) {
        this.widenWindow = widenWindow;
    }

    @Override
    void update(int delta) {
        // TODO: the same four steps as in version A, but make the update correct
        //       for any number of concurrent threads. Keep the Thread.yield() call
        //       between the read and the write: your solution must survive it.
        synchronized (this) {
            int newPrice = price;
            if (widenWindow) {
                Thread.yield();
            }
            newPrice += delta;
            price = newPrice;
        }
    }

    @Override
    int get() {
        // TODO: return the current price. Make sure that every thread
        //       sees the latest price.
        synchronized (this) {
            return price;
        }
    }
}
