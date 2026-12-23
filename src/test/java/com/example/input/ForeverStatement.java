package com.example.input;

/** for statements that are missing some or all of their initialisers, expression and updaters
 *
 * <p>Without an expression there's nothing to decide whether the loop continues, so the only way
 * out of the loop is a break, return or throw. Which is more or less what Alphaville were getting at
 * when they asked whether you'd really want to live forever.
 */
public class ForeverStatement {

    // gv-style: { @import "JavaToGraphviz.css"; }

    // forever young; the only way out is a break
    public void testForeverYoung() {
        // gv: start of method
        int birthdays = 0;
        for (;;) {
            birthdays++;
            if (birthdays > 3) {
                break;
            }
        }
        System.out.println(birthdays);
    }

    // do you really want to live forever ? forever and ever ?
    public void testDoYouReallyWantToLiveForever() {
        // gv: start of method
        for (int birthdays = 0; ; ) {
            if (birthdays > 3) {
                return;
            }
            birthdays++;
        }
    }

    // another year older whether you like it or not; the updater does the ageing, not the loop body
    public void testAnotherYearOlder() {
        // gv: start of method
        int birthdays = 0;
        for (; ; birthdays++) {
            if (birthdays > 3) {
                break;
            }
        }
        System.out.println(birthdays);
    }

    // heaven can wait, so we carry on until we feel like leaving
    public void testHeavenCanWait() {
        // gv: start of method
        for (;;) {
            if (Math.random() > 0.5) {
                continue;
            }
            System.out.println("tick");
            if (Math.random() > 0.9) {
                return;
            }
        }
    }

    // not quite forever; just until you hit the limit
    public void testNotQuiteForever(int limit) {
        // gv: start of method
        int birthdays = 0;
        for (; birthdays < limit; ) {
            birthdays++;
        }
        System.out.println(birthdays);
    }

}
