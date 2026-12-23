package com.example.input;

/** switch statements and switch expressions that use rule-style ( '->' ) cases, cases with multiple labels,
 * and 'yield'.
 *
 * <p>Rule-style cases don't fall through to the next case. The body of a rule in a switch expression
 * yields its value to the switch expression.
 */
public class SwitchArrow {

    // gv-style: { @import "JavaToGraphviz.css"; }

    public enum Colour { RED, GREEN, BLUE }

    // rule-style cases in a switch statement; one with multiple labels, one with a block that breaks early,
    // and one that throws
    public void testArrowStatement(int i) {
        // gv: start of method
        switch (i) {
            case 1, 2 -> System.out.println("one or two");
            case 3 -> {
                System.out.println("three");
                if (i > 2) {
                    break;
                }
                System.out.println("not three");
            }
            case 4 -> throw new IllegalArgumentException("four");
            default -> System.out.println("other");
        }
        System.out.println("after");
    }

    // no default case, so there's a way past all of the cases
    public void testArrowStatementNoDefault(Colour c) {
        // gv: start of method
        switch (c) {
            case RED -> System.out.println("red");
            case GREEN, BLUE -> System.out.println("green or blue");
        }
        System.out.println("after");
    }

    // rule-style cases in a switch expression; the values are yielded implicitly, or by a 'yield' in a block
    public int testArrowExpression(int i) {
        // gv: start of method
        int result = switch (i) {
            case 1, 2 -> 10;
            case 3 -> {
                int j = i * 2;
                yield j;
            }
            default -> throw new IllegalStateException("unexpected " + i);
        };
        return result;
    }

    // old-style cases in a switch expression, which can fall through ( but must yield eventually )
    public String testYieldExpression(Colour c) {
        // gv: start of method
        return switch (c) {
            case RED:
                yield "r";
            case GREEN:
            case BLUE:
                String s = "gb";
                yield s;
        };
    }

    // a yield can leave loops inside a switch expression
    public int testYieldFromLoop(int[] values, int target) {
        // gv: start of method
        return switch (target) {
            case 0 -> 0;
            default -> {
                for (int v : values) {
                    if (v == target) {
                        yield v;
                    }
                }
                yield -1;
            }
        };
    }

    // a switch statement inside a switch expression; the rules in the inner switch don't yield to the outer one
    public int testNestedSwitch(int a, int b) {
        // gv: start of method
        return switch (a) {
            case 1 -> {
                switch (b) {
                    case 1 -> System.out.println("a1b1");
                    default -> System.out.println("a1");
                }
                yield 1;
            }
            default -> 0;
        };
    }

    // gv-option: centralSwitch=true

    public void testCentralArrowStatement(int i) {
        // gv: start of method
        switch (i) {
            case 1, 2 -> System.out.println("one or two");
            case 3 -> {
                System.out.println("three");
            }
            default -> System.out.println("other");
        }
        System.out.println("after");
    }

    public String testCentralArrowExpression(int i) {
        // gv: start of method
        String s = switch (i) {
            case 1, 2 -> "one or two";
            case 3 -> {
                String t = "th" + "ree";
                yield t;
            }
            default -> "other";
        };
        return s;
    }

}
