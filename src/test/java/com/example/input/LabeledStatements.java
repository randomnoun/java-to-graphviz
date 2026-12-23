package com.example.input;

/** labelled statements that aren't loops
 *
 * <p>Any statement can be labelled, and a labelled statement can be left early with 'break label'.
 * ( labelled loops are in the ContinueBreakLabel tests )
 */
public class LabeledStatements {

    // gv-style: { @import "JavaToGraphviz.css"; }

    public void testLabeledBlock(boolean a, boolean b) {
        // gv: start of method
        System.out.println("before");
        found: {
            if (a) {
                break found;
            }
            System.out.println("not a");
            if (b) {
                break found;
            }
            System.out.println("not b either");
        }
        System.out.println("after");
    }

    public void testLabeledSwitch(int i) {
        // gv: start of method
        sw: switch (i) {
            case 1:
                if (i > 0) {
                    break sw;
                }
                System.out.println("one");
                break;
            default:
                System.out.println("other");
        }
        System.out.println("after");
    }

    // an unlabelled break or continue inside a labelled block still refers to the enclosing loop
    public void testLabeledBlockInLoop(int[] values) {
        // gv: start of method
        for (int v : values) {
            check: {
                if (v < 0) {
                    break check; // leaves the block, and carries on with the rest of the loop body
                }
                if (v == 0) {
                    continue; // next iteration of the loop
                }
                if (v > 100) {
                    break; // leaves the loop
                }
                System.out.println(v);
            }
            System.out.println("end of iteration");
        }
    }

    public void testNestedLabeledBlocks(boolean a, boolean b) {
        // gv: start of method
        outer: {
            inner: {
                if (a) {
                    break outer;
                }
                if (b) {
                    break inner;
                }
                System.out.println("neither");
            }
            System.out.println("end of inner");
        }
        System.out.println("end of outer");
    }

}
