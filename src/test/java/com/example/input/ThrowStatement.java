package com.example.input;

/** throw test cases
 *
 * <p>The expression being thrown is evaluated before the exception is thrown.
 */
public class ThrowStatement {

    // gv-style: { @import "JavaToGraphviz.css"; }

    private RuntimeException createException(int code, String message) {
        return new RuntimeException(message + code);
    }

    public void testThrowNew(int i) {
        // gv: start of method
        if (i < 0) {
            throw new IllegalArgumentException("negative " + i);
        }
        System.out.println(i);
    }

    public void testThrowVariable() throws Exception {
        // gv: start of method
        Exception e = new Exception("saved for later");
        throw e;
    }

    public void testThrowMethodResult() {
        // gv: start of method
        throw createException(1, "hello");
    }

    public void testThrowInCatch() {
        // gv: start of method
        try {
            System.out.println("try");
        } catch (RuntimeException re) {
            throw new IllegalStateException("wrapped", re);
        }
    }

}
