package org.threads.stockboard;

/**
 * Part 2, version A: the price is protected only in the way you fixed Part 1.
 */
class PriceBoardA extends PriceBoard {
    volatile int price = 0;
    // TODO: declare the field that holds the price (type int, initial value 0).
    //       Protect it only in the way you fixed flagB in Part 1.

    private final boolean widenWindow;

    /** @param widenWindow if true, yield between the read and the write (given) */
    PriceBoardA(boolean widenWindow) {
        this.widenWindow = widenWindow;
    }

    @Override
    void update(int delta) {
        // TODO: implement the update in separate, explicit steps:
        //   1. read the current price into a local variable
        //   2. if (widenWindow) Thread.yield();
        //   3. compute the new price: current + delta
        //   4. write the new price back to the field
        int newPrice = price;
        if (widenWindow) {
            Thread.yield();
        }
        newPrice += delta;
        price = newPrice;
    }

    @Override
    int get() {
        // TODO: return the current price
        return price;
    }
}
