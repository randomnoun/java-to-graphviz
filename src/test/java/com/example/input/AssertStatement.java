package com.example.input;

/** assert test cases, as explained by Donald Rumsfeld
 *
 * <p>An assertion either carries on to the next statement, or throws an AssertionError
 * ( after evaluating the message, if there is one ).
 *
 * <p>There are known knowns, the things we know we know. There are known unknowns,
 * the things we know we don't know. But there are also unknown unknowns; the ones we don't know we don't know.
 */
public class AssertStatement {

    // gv-style: { @import "JavaToGraphviz.css"; }

    private String theOnesWeDontKnowWeDontKnow() {
        return "we don't know what we don't know";
    }

    // known knowns; we know that we know this, so there's nothing to say if it turns out we're wrong
    public void testKnownKnowns(int thingsWeKnow) {
        // gv: start of method
        assert thingsWeKnow > 0;
        System.out.println(thingsWeKnow);
    }

    // known unknowns; we know that there's something we don't know, and we're prepared to say so
    public void testKnownUnknowns(int thingsWeDontKnow) {
        // gv: start of method
        assert thingsWeDontKnow > 0 : "we know that we don't know: " + thingsWeDontKnow;
        System.out.println(thingsWeDontKnow);
    }

    // unknown unknowns; we only find out about these when the assertion fails and something catches it
    public void testUnknownUnknowns(int thingsWeKnow) {
        // gv: start of method
        try {
            assert thingsWeKnow != 0 : theOnesWeDontKnowWeDontKnow();
            System.out.println(thingsWeKnow);
        } catch (AssertionError ae) {
            System.out.println("it's the ones we don't know we don't know that tend to be the difficult ones");
        }
    }

}
