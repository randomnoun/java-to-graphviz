package com.example.input;

/** expressions that were added in java 15 and 16; text blocks, and instanceof patterns.
 *
 */
public class Java17Expressions {

    // gv-style: { @import "JavaToGraphviz.css"; }

    public void testTextBlock() {
        // gv: start of method
        String s = """
            Hello,
              "world"
            """;
        System.out.println(s);
    }

    // the pattern variable is only in scope when the instanceof is true
    public void testInstanceofPattern(Object o) {
        // gv: start of method
        if (o instanceof String s && s.length() > 3) {
            System.out.println("long string " + s);
        } else if (!(o instanceof Integer i)) {
            System.out.println("not an integer");
        } else {
            System.out.println(i + 1);
        }
    }

}
