package com.example.input;

import java.util.HashMap;
import java.util.Map;

/** static and instance initializer blocks
 *
 * <p>These are drawn in the same way as methods.
 */
public class InitializerBlocks {

    // gv-style: { @import "JavaToGraphviz.css"; }

    static final Map<String, String> NAMES = new HashMap<>();
    int instanceCount;

    static {
        // gv: start of static initializer
        NAMES.put("a", "alpha");
        NAMES.put("b", "beta");
        if (NAMES.isEmpty()) {
            throw new IllegalStateException("no names");
        }
    }

    {
        // gv: start of instance initializer
        instanceCount = 1;
        System.out.println("constructing");
    }

    public InitializerBlocks() {
        // gv: start of constructor
        System.out.println("constructor");
    }

    public void testMethod() {
        // gv: start of method
        System.out.println(NAMES.size());
    }

}
